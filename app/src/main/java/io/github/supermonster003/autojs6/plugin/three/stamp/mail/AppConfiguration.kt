package io.github.supermonster003.autojs6.plugin.three.stamp.mail

import android.content.Context
import android.content.res.ColorStateList
import android.content.ComponentCallbacks
import android.content.res.Configuration
import android.content.res.Resources
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.os.LocaleList
import android.util.TypedValue
import android.view.Gravity
import android.view.Menu
import android.view.View
import android.view.ViewGroup
import android.view.WindowInsetsController
import android.widget.Button
import android.widget.CheckedTextView
import android.widget.CompoundButton
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.Switch
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.appcompat.content.res.AppCompatResources
import androidx.appcompat.widget.SwitchCompat
import androidx.appcompat.widget.Toolbar
import androidx.core.graphics.drawable.DrawableCompat
import com.google.android.material.button.MaterialButton
import com.google.android.material.progressindicator.BaseProgressIndicator
import java.util.Locale
import kotlin.math.max
import kotlin.math.min
import kotlin.math.pow

internal data class ResolvedApplicationSettings(
    val settings: ApplicationSettings,
    val hostResult: AutoJs6HostSettingsResult?,
)

internal object ApplicationSettingsResolver {
    fun resolve(context: Context): ResolvedApplicationSettings {
        val store = ApplicationSettingsStore(context)
        val stored = store.load()
        val followsHost = stored.themeSelection == AppThemeSelection.FOLLOW_AUTOJS6 ||
            stored.darkMode == AppDarkMode.FOLLOW_AUTOJS6 ||
            stored.language == AppLanguage.FOLLOW_AUTOJS6
        if (!followsHost) return ResolvedApplicationSettings(stored, null)

        val host = AutoJs6HostSettingsClient.query(context)
        // Keep the user's intent to follow AutoJs6 even while the host is absent. Resolution
        // falls back at runtime, so installing or re-enabling AutoJs6 later resumes following it
        // without silently rewriting the preference.
        return ResolvedApplicationSettings(stored, host)
    }
}

internal object AppConfiguration {
    /**
     * The night mode the screens are drawn with. The system's is the one of the process: while a
     * recorded mode is being replaced, the configuration of an Activity can still carry the old one.
     */
    fun dark(resolved: ResolvedApplicationSettings): Boolean {
        val systemDark = Resources.getSystem().configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK ==
            Configuration.UI_MODE_NIGHT_YES
        val host = resolved.hostResult?.snapshot
        if (resolved.settings.darkMode != AppDarkMode.FOLLOW_AUTOJS6 || host == null) {
            return AppSettingsPolicy.resolveDarkMode(resolved.settings.darkMode, systemDark)
        }
        return when (host.darkModePolicy) {
            AutoJs6DarkModePolicy.FOLLOW_SYSTEM -> systemDark
            AutoJs6DarkModePolicy.LIGHT -> false
            AutoJs6DarkModePolicy.DARK -> true
        }
    }

    fun wrap(base: Context, resolved: ResolvedApplicationSettings = ApplicationSettingsResolver.resolve(base)): Context {
        val settings = resolved.settings
        val host = resolved.hostResult?.snapshot
        val configuration = Configuration(base.resources.configuration)
        val resolvedDark = dark(resolved)
        configuration.uiMode = configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK.inv() or
            if (resolvedDark) Configuration.UI_MODE_NIGHT_YES else Configuration.UI_MODE_NIGHT_NO

        val locale = AppSettingsPolicy.resolveLanguageTag(
            settings.language,
            host?.resolvedLanguageTag,
        )?.let(Locale::forLanguageTag)
        if (locale != null) {
            configuration.setLocale(locale)
            configuration.setLocales(LocaleList(locale))
            configuration.setLayoutDirection(locale)
        }
        return base.createConfigurationContext(configuration)
    }
}

internal object AppColorPolicy {
    fun luminance(color: Int): Double {
        fun channel(shift: Int): Double {
            val value = (color shr shift and 0xFF) / 255.0
            return if (value <= 0.04045) value / 12.92 else ((value + 0.055) / 1.055).pow(2.4)
        }
        return 0.2126 * channel(16) + 0.7152 * channel(8) + 0.0722 * channel(0)
    }

    /** Matches the light/dark foreground decision used by AutoJs6. */
    fun onThemeColor(themeColor: Int, darkSurface: Boolean): Int {
        val threshold = if (darkSurface) 0.141 else 0.224
        return if (luminance(themeColor) >= threshold) OPAQUE_BLACK else OPAQUE_WHITE
    }

    fun contrastRatio(first: Int, second: Int): Double {
        val lighter = max(luminance(first), luminance(second))
        val darker = min(luminance(first), luminance(second))
        return (lighter + 0.05) / (darker + 0.05)
    }

    /** Chooses the higher-contrast opaque foreground for a filled control or badge. */
    fun onFilledColor(backgroundColor: Int): Int =
        if (
            contrastRatio(OPAQUE_BLACK, backgroundColor) >=
            contrastRatio(OPAQUE_WHITE, backgroundColor)
        ) {
            OPAQUE_BLACK
        } else {
            OPAQUE_WHITE
        }

    /**
     * Keeps the accent hue while moving it toward a neutral endpoint only as far as needed for
     * the minimum contrast. Both directions are considered because mid-tone backgrounds can make
     * either a lighter or a darker result valid, with one requiring less adjustment.
     */
    fun readableAccent(themeColor: Int, backgroundColor: Int): Int {
        if (contrastRatio(themeColor, backgroundColor) >= MINIMUM_TEXT_CONTRAST) return themeColor

        fun adjustedToward(target: Int): Int? {
            if (contrastRatio(target, backgroundColor) < MINIMUM_TEXT_CONTRAST) return null
            var low = 0.0
            var high = 1.0
            repeat(18) {
                val middle = (low + high) / 2.0
                val candidate = blend(themeColor, target, middle)
                if (contrastRatio(candidate, backgroundColor) >= MINIMUM_TEXT_CONTRAST) {
                    high = middle
                } else {
                    low = middle
                }
            }
            return blend(themeColor, target, high)
        }

        val sourceLuminance = luminance(themeColor)
        return listOfNotNull(
            adjustedToward(OPAQUE_BLACK),
            adjustedToward(OPAQUE_WHITE),
        ).minByOrNull { candidate ->
            kotlin.math.abs(luminance(candidate) - sourceLuminance)
        }
            // At a 4.5:1 target one of black or white is always reachable. Keep a defensive
            // fallback in case the threshold changes later.
            ?: onFilledColor(backgroundColor)
    }

    /**
     * Builds the high-emphasis fill from an arbitrary seed without lowering its value. Very pale
     * colors gain only enough chroma to remain recognizable, so buttons keep the seed's brightness
     * instead of becoming muddy after contrast correction.
     */
    fun dynamicPrimary(themeColor: Int): Int {
        val hsv = FloatArray(3).also { Color.colorToHSV(themeColor, it) }
        if (hsv[1] >= 0.06f && hsv[1] < MINIMUM_DYNAMIC_SATURATION) {
            hsv[1] = MINIMUM_DYNAMIC_SATURATION
        }
        return Color.HSVToColor(hsv)
    }

    /** Text/icon accent derived separately from the brighter high-emphasis fill. */
    fun dynamicAccent(themeColor: Int, backgroundColor: Int): Int =
        readableAccent(dynamicPrimary(themeColor), backgroundColor)

    /** Tints a neutral surface while retaining WCAG text contrast against its foreground. */
    fun harmonizeSurface(
        referenceColor: Int,
        accentColor: Int,
        foregroundColor: Int,
        ratio: Double,
    ): Int {
        val requested = ratio.coerceIn(0.0, 1.0)
        val candidate = blend(referenceColor, accentColor, requested)
        if (contrastRatio(candidate, foregroundColor) >= MINIMUM_TEXT_CONTRAST) return candidate
        var low = 0.0
        var high = requested
        repeat(18) {
            val middle = (low + high) / 2.0
            if (
                contrastRatio(
                    blend(referenceColor, accentColor, middle),
                    foregroundColor,
                ) >= MINIMUM_TEXT_CONTRAST
            ) {
                low = middle
            } else {
                high = middle
            }
        }
        return blend(referenceColor, accentColor, low)
    }

    fun withAlpha(color: Int, alpha: Int): Int = color and 0xFFFFFF or (alpha.coerceIn(0, 255) shl 24)

    private fun blend(first: Int, second: Int, ratio: Double): Int {
        fun channel(shift: Int): Int {
            val start = first shr shift and 0xFF
            val end = second shr shift and 0xFF
            return (start + (end - start) * ratio).toInt().coerceIn(0, 255)
        }
        return -0x1000000 or (channel(16) shl 16) or (channel(8) shl 8) or channel(0)
    }

    private const val MINIMUM_TEXT_CONTRAST = 4.5
    private const val MINIMUM_DYNAMIC_SATURATION = 0.28f
    private const val OPAQUE_BLACK = -0x1000000
    private const val OPAQUE_WHITE = -0x1
}

internal data class AppThemePalette(
    val primary: Int,
    val onPrimary: Int,
    val accent: Int,
    val windowBackground: Int,
    val surface: Int,
    val surfaceVariant: Int,
    val outline: Int,
    val primaryText: Int,
    val secondaryText: Int,
    val divider: Int,
    val isDark: Boolean,
) {
    companion object {
        fun resolve(context: Context, resolved: ResolvedApplicationSettings = ApplicationSettingsResolver.resolve(context)): AppThemePalette {
            val settings = resolved.settings
            val themeSeed = AppSettingsPolicy.resolveThemeColor(
                settings,
                resolved.hostResult?.snapshot?.themeColorPrimary,
            )
            val background = context.getColor(R.color.mail_window_background)
            val dark = context.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK == Configuration.UI_MODE_NIGHT_YES
            val roles = ThemeAccentRoles.fromSeed(themeSeed, dark)
            val accentSeed = if (settings.themeSelection == AppThemeSelection.FOLLOW_AUTOJS6)
                resolved.hostResult?.snapshot?.themeColorAccent ?: themeSeed else themeSeed
            val primary = roles.primary
            val accent = AppColorPolicy.readableAccent(ThemeAccentRoles.fromSeed(accentSeed, dark).primary, background)
            return AppThemePalette(
                primary = primary,
                onPrimary = roles.onPrimary,
                accent = accent,
                windowBackground = background,
                surface = context.getColor(R.color.mail_surface),
                surfaceVariant = context.getColor(R.color.mail_surface_variant),
                outline = context.getColor(R.color.mail_outline),
                primaryText = context.getColor(R.color.mail_text_primary),
                secondaryText = context.getColor(R.color.mail_text_secondary),
                divider = context.getColor(R.color.mail_divider),
                isDark = context.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK == Configuration.UI_MODE_NIGHT_YES,
            )
        }
    }
}

/**
 * Base class for the standalone screens. It re-reads the persisted application settings (and,
 * when following AutoJs6, the host's appearance contract) before each screen attaches, then keeps
 * the created UI stable: [onResume] recreates the Activity only when the persisted revision or the
 * host appearance actually changed, so background/foreground round-trips never rebuild screens.
 */
abstract class ConfiguredActivity : AppCompatActivity() {
    internal lateinit var appPalette: AppThemePalette
        private set

    /** The dialog the kit helpers showed last; dismissed with the screen so a recreation never leaks a window. */
    internal var presentedDialog: AlertDialog? = null
        set(value) {
            field?.takeIf { it !== value && it.isShowing }?.dismiss()
            field = value
        }

    private var appliedSettingsRevision = Long.MIN_VALUE
    private var appliedHostAppearanceSignature: Int? = null
    private var recreationRequested = false
    private var interactionStarted = false
    private var attachedSettings: ResolvedApplicationSettings? = null
    private var attachedHostSignature: Int? = null
    private var attachedDark = false
    private val processConfiguration = object : ComponentCallbacks {
        /**
         * The process can get its new night mode after a screen was recreated for it, with no further
         * callback to the screen.
         */
        override fun onConfigurationChanged(newConfig: Configuration) {
            if (lifecycle.currentState.isAtLeast(androidx.lifecycle.Lifecycle.State.RESUMED)) refreshCreatedAppearance()
        }

        @Deprecated("Deprecated in Java")
        override fun onLowMemory() = Unit
    }
    private val hostAppearanceListener: () -> Unit = {
        if (lifecycle.currentState.isAtLeast(androidx.lifecycle.Lifecycle.State.RESUMED)) refreshCreatedAppearance()
    }

    override fun attachBaseContext(newBase: Context) {
        ApplicationNightModeSync.sync(newBase)
        val resolved = ApplicationSettingsResolver.resolve(newBase)
        attachedSettings = resolved
        attachedHostSignature = hostAppearanceSignature(resolved.settings, resolved.hostResult?.snapshot, Resources.getSystem().configuration)
        attachedDark = AppConfiguration.dark(resolved)
        val configuredBase = AppConfiguration.wrap(newBase, resolved)
        val configuredNightMode = configuredBase.resources.configuration.uiMode and
            Configuration.UI_MODE_NIGHT_MASK
        delegate.localNightMode = if (configuredNightMode == Configuration.UI_MODE_NIGHT_YES) {
            AppCompatDelegate.MODE_NIGHT_YES
        } else {
            AppCompatDelegate.MODE_NIGHT_NO
        }
        super.attachBaseContext(configuredBase)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        LauncherIcons.normalizeAsync(this)
        appliedSettingsRevision = ApplicationSettingsStore(this).revision()
        appliedHostAppearanceSignature = attachedHostSignature
        appPalette = AppThemePalette.resolve(this, requireNotNull(attachedSettings))
        applyWindowAppearance()
    }

    override fun onDestroy() {
        presentedDialog = null
        super.onDestroy()
    }

    override fun onStart() {
        super.onStart()
        AutoJs6HostSettingsClient.addListener(hostAppearanceListener)
        applicationContext.registerComponentCallbacks(processConfiguration)
    }

    override fun onStop() {
        AutoJs6HostSettingsClient.removeListener(hostAppearanceListener)
        applicationContext.unregisterComponentCallbacks(processConfiguration)
        super.onStop()
    }

    /** A changed appearance reaches the system before the relaunch, so both land together. */
    override fun recreate() {
        ApplicationNightModeSync.sync(this)
        super.recreate()
    }

    override fun onUserInteraction() {
        super.onUserInteraction()
        interactionStarted = true
    }

    override fun onResume() {
        super.onResume()
        interactionStarted = false
        refreshCreatedAppearance()
        AutoJs6HostSettingsClient.refresh(this, force = true)
    }

    private fun currentHostAppearanceSignature(): Int? {
        val settings = ApplicationSettingsStore(this).load()
        val follows = settings.themeSelection == AppThemeSelection.FOLLOW_AUTOJS6 ||
            settings.darkMode == AppDarkMode.FOLLOW_AUTOJS6 || settings.language == AppLanguage.FOLLOW_AUTOJS6
        if (!follows) return null
        return hostAppearanceSignature(settings, AutoJs6HostSettingsClient.query(this).snapshot,
            Resources.getSystem().configuration)
    }

    private fun hostAppearanceSignature(settings: ApplicationSettings, host: AutoJs6HostSettingsSnapshot?, system: Configuration): Int? {
        val followsColor = settings.themeSelection == AppThemeSelection.FOLLOW_AUTOJS6
        val followsNight = settings.darkMode == AppDarkMode.FOLLOW_AUTOJS6
        val followsLanguage = settings.language == AppLanguage.FOLLOW_AUTOJS6
        if (!followsColor && !followsNight && !followsLanguage) return null
        val night = when (host?.darkModePolicy) {
            AutoJs6DarkModePolicy.LIGHT -> false
            AutoJs6DarkModePolicy.DARK -> true
            else -> system.uiMode and Configuration.UI_MODE_NIGHT_MASK == Configuration.UI_MODE_NIGHT_YES
        }
        return listOf(
            if (followsColor) host?.themeColorPrimary ?: AppSettingsPolicy.AUTOJS6_DEFAULT_THEME_COLOR else null,
            if (followsColor) host?.themeColorAccent ?: AppSettingsPolicy.AUTOJS6_DEFAULT_THEME_COLOR else null,
            if (followsNight) night else null,
            if (followsLanguage) host?.resolvedLanguageTag?.takeIf(String::isNotBlank) ?: system.locales[0].toLanguageTag() else null,
        ).hashCode()
    }

    private fun refreshCreatedAppearance() {
        if (recreationRequested || isFinishing || isDestroyed) return
        val localChanged = ApplicationSettingsStore(this).revision() != appliedSettingsRevision
        // A process started under a recorded night mode sees that mode as the system's, so AutoJs6
        // beginning to follow the system looks like no change until the new mode is recorded.
        val hostChanged = currentHostAppearanceSignature() != appliedHostAppearanceSignature ||
            ApplicationNightModeSync.pending(this) || AppConfiguration.dark(ApplicationSettingsResolver.resolve(this)) != attachedDark
        if (localChanged || (hostChanged && !interactionStarted && presentedDialog?.isShowing != true)) {
            recreationRequested = true
            recreate()
        }
    }

    internal fun createAppToolbar(
        @StringRes titleResource: Int,
        showBack: Boolean,
        subtitleText: CharSequence? = null,
    ): Toolbar = Toolbar(this).apply {
        title = getString(titleResource)
        subtitle = subtitleText
        setBackgroundColor(appPalette.windowBackground)
        // Pin explicit text appearances so Material toolbar defaults cannot shift metrics.
        setTitleTextAppearance(this@ConfiguredActivity, R.style.AppToolbarTitle)
        setSubtitleTextAppearance(this@ConfiguredActivity, R.style.AppToolbarSubtitle)
        setTitleTextColor(appPalette.primaryText)
        setSubtitleTextColor(appPalette.secondaryText)
        // AppCompat intentionally uses a taller action bar on large screens (normally 64 dp
        // instead of 56 dp). Keeping a hard-coded phone minimum lets the Toolbar grow to the
        // tablet height while still aligning its children against the shorter minimum, which
        // shifts navigation and action icons vertically on some vendor builds.
        minimumHeight = resolvedActionBarHeight()
        setContentInsetsRelative(uiDp(16), uiDp(8))
        this@ConfiguredActivity.setSupportActionBar(this)
        supportActionBar?.setDisplayHomeAsUpEnabled(showBack)
        if (showBack) {
            navigationIcon = tintedDrawable(R.drawable.ic_arrow_back_24, appPalette.primaryText)
            setNavigationContentDescription(R.string.navigation_back)
            setNavigationOnClickListener { finish() }
        }
        post { tintToolbarIcons(this) }
    }

    private fun resolvedActionBarHeight(): Int {
        val value = TypedValue()
        val resolved = theme.resolveAttribute(
            androidx.appcompat.R.attr.actionBarSize,
            value,
            true,
        )
        return if (resolved && value.type == TypedValue.TYPE_DIMENSION) {
            TypedValue.complexToDimensionPixelSize(value.data, resources.displayMetrics)
        } else {
            uiDp(56)
        }
    }

    internal fun createStatusBarBackground(): View = View(this).apply {
        setBackgroundColor(appPalette.windowBackground)
    }

    internal fun tintToolbarIcons(toolbar: Toolbar) {
        centerToolbarChildren(toolbar)
        toolbar.navigationIcon = toolbar.navigationIcon?.tinted(appPalette.primaryText)
        toolbar.overflowIcon = toolbar.overflowIcon?.tinted(appPalette.primaryText)
        toolbar.menu.tintIcons(appPalette.primaryText)
        toolbar.collapseIcon = toolbar.collapseIcon?.tinted(appPalette.primaryText)
    }

    private fun centerToolbarChildren(toolbar: Toolbar) {
        for (index in 0 until toolbar.childCount) {
            val child = toolbar.getChildAt(index)
            val params = child.layoutParams as? Toolbar.LayoutParams ?: continue
            val horizontalGravity = if (params.gravity >= 0) {
                params.gravity and Gravity.RELATIVE_HORIZONTAL_GRAVITY_MASK
            } else {
                Gravity.NO_GRAVITY
            }
            val centeredGravity = horizontalGravity or Gravity.CENTER_VERTICAL
            if (params.gravity != centeredGravity) {
                params.gravity = centeredGravity
                child.layoutParams = params
            }
        }
    }

    internal fun applyThemeToControls(root: View) {
        when (root) {
            is SwitchCompat -> {
                root.thumbTintList = switchThumbTintList()
                root.trackTintList = switchTrackTintList()
            }
            is Switch -> {
                root.thumbTintList = switchThumbTintList()
                root.trackTintList = switchTrackTintList()
            }
            is CompoundButton -> root.buttonTintList = controlTintList()
            is CheckedTextView -> root.checkMarkTintList = controlTintList()
            is EditText -> tintEditText(root)
            // Material progress indicators ignore progressTintList; keep this branch above
            // the plain ProgressBar one, which they subclass.
            is BaseProgressIndicator<*> -> {
                root.setIndicatorColor(appPalette.accent)
                root.trackColor = AppColorPolicy.withAlpha(appPalette.accent, 0x33)
            }
            is ProgressBar -> {
                root.progressTintList = ColorStateList.valueOf(appPalette.accent)
                root.indeterminateTintList = ColorStateList.valueOf(appPalette.accent)
            }
            // Kit-built Material buttons manage their own palette tints.
            is MaterialButton -> Unit
            is Button -> {
                root.backgroundTintList = ColorStateList.valueOf(appPalette.primary)
                root.setTextColor(appPalette.onPrimary)
            }
        }
        if (root is ViewGroup) {
            for (index in 0 until root.childCount) applyThemeToControls(root.getChildAt(index))
        }
    }

    internal fun tintDialogButtons(dialog: AlertDialog) {
        presentedDialog = dialog
        val width = min(uiDp(560), resources.displayMetrics.widthPixels - uiDp(48))
        val maxHeight = (resources.displayMetrics.heightPixels * 0.85f).toInt()
        dialog.window?.setLayout(width, ViewGroup.LayoutParams.WRAP_CONTENT)
        dialog.window?.decorView?.addOnLayoutChangeListener { _, _, _, _, bottom, _, _, _, _ ->
            if (bottom > maxHeight) dialog.window?.setLayout(width, maxHeight)
        }
        dialog.findViewById<android.widget.TextView>(androidx.appcompat.R.id.alertTitle)?.apply {
            setTextColor(appPalette.primaryText)
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 20f)
        }
        dialog.listView?.let { list ->
            val painted = java.util.WeakHashMap<View, Boolean>()
            fun tintVisibleRows() {
                for (index in 0 until list.childCount) {
                    val child = list.getChildAt(index)
                    if (painted.put(child, true) == null) applyThemeToControls(child)
                }
            }
            // Multi-choice platform rows are created after show(), including when scrolled.
            // Tint each new row once; a pre-layout tree walk misses those check marks.
            list.viewTreeObserver.addOnGlobalLayoutListener { tintVisibleRows() }
            tintVisibleRows()
        }
        listOf(
            AlertDialog.BUTTON_POSITIVE,
            AlertDialog.BUTTON_NEGATIVE,
            AlertDialog.BUTTON_NEUTRAL,
        ).forEach { button ->
            dialog.getButton(button)?.setTextColor(appPalette.accent)
        }
    }

    internal fun tintEditText(editText: EditText) {
        editText.backgroundTintList = controlTintList()
        editText.highlightColor = AppColorPolicy.withAlpha(appPalette.accent, 0x55)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            editText.textCursorDrawable = editText.textCursorDrawable?.tinted(appPalette.accent)
            editText.textSelectHandle?.tinted(appPalette.accent)
                ?.let(editText::setTextSelectHandle)
            editText.textSelectHandleLeft?.tinted(appPalette.accent)
                ?.let(editText::setTextSelectHandleLeft)
            editText.textSelectHandleRight?.tinted(appPalette.accent)
                ?.let(editText::setTextSelectHandleRight)
        }
    }

    internal fun controlTintList(): ColorStateList = ColorStateList(
        arrayOf(
            intArrayOf(-android.R.attr.state_enabled),
            intArrayOf(android.R.attr.state_checked),
            intArrayOf(android.R.attr.state_focused),
            intArrayOf(),
        ),
        intArrayOf(
            AppColorPolicy.withAlpha(appPalette.secondaryText, 0x66),
            appPalette.accent,
            appPalette.accent,
            appPalette.secondaryText,
        ),
    )

    internal fun switchThumbTintList(): ColorStateList = ColorStateList(
        arrayOf(
            intArrayOf(-android.R.attr.state_enabled),
            intArrayOf(android.R.attr.state_checked),
            intArrayOf(),
        ),
        intArrayOf(
            AppColorPolicy.withAlpha(appPalette.secondaryText, 0x55),
            appPalette.accent,
            appPalette.secondaryText,
        ),
    )

    internal fun switchTrackTintList(): ColorStateList = ColorStateList(
        arrayOf(
            intArrayOf(-android.R.attr.state_enabled),
            intArrayOf(android.R.attr.state_checked),
            intArrayOf(),
        ),
        intArrayOf(
            AppColorPolicy.withAlpha(appPalette.secondaryText, 0x24),
            AppColorPolicy.withAlpha(appPalette.accent, 0x66),
            AppColorPolicy.withAlpha(appPalette.secondaryText, 0x4D),
        ),
    )

    internal fun tintedDrawable(@DrawableRes resource: Int, color: Int) =
        AppCompatResources.getDrawable(this, resource)?.tinted(color)

    internal fun uiDp(value: Int): Int = (value * resources.displayMetrics.density).toInt()

    @Suppress("DEPRECATION")
    private fun applyWindowAppearance() {
        window.statusBarColor = appPalette.windowBackground
        // Android 7 cannot draw dark navigation buttons; keep an opaque dark surface for them.
        val navigationBackground = if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
            0xff121212.toInt()
        } else {
            appPalette.windowBackground
        }
        window.navigationBarColor = navigationBackground
        val lightStatusBackground = AppColorPolicy.luminance(appPalette.windowBackground) >= 0.179
        val lightNavigationBackground = AppColorPolicy.luminance(navigationBackground) >= 0.179
        val decorView = window.decorView
        decorView.post {
            if (isFinishing || isDestroyed) return@post
            applySystemBarIconAppearance(
                decorView,
                lightStatusBackground,
                lightNavigationBackground,
            )
        }
    }

    private fun applySystemBarIconAppearance(
        decorView: View,
        lightStatusBackground: Boolean,
        lightNavigationBackground: Boolean,
    ) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            var appearance = 0
            var mask = WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS
            if (lightStatusBackground) appearance = appearance or
                WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS
            mask = mask or WindowInsetsController.APPEARANCE_LIGHT_NAVIGATION_BARS
            if (lightNavigationBackground) appearance = appearance or
                WindowInsetsController.APPEARANCE_LIGHT_NAVIGATION_BARS
            decorView.windowInsetsController?.setSystemBarsAppearance(appearance, mask)
        } else {
            @Suppress("DEPRECATION")
            var visibility = decorView.systemUiVisibility
            @Suppress("DEPRECATION")
            visibility = if (lightStatusBackground) {
                visibility or View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
            } else {
                visibility and View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR.inv()
            }
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                @Suppress("DEPRECATION")
                visibility = if (lightNavigationBackground) {
                    visibility or View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR
                } else {
                    visibility and View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR.inv()
                }
            }
            @Suppress("DEPRECATION")
            decorView.systemUiVisibility = visibility
        }
    }

    private fun android.graphics.drawable.Drawable.tinted(color: Int) =
        DrawableCompat.wrap(mutate()).also { drawable -> DrawableCompat.setTint(drawable, color) }

    private fun Menu.tintIcons(color: Int) {
        for (index in 0 until size()) {
            val item = getItem(index)
            item.icon = item.icon?.tinted(color)
            item.subMenu?.tintIcons(color)
        }
    }
}
