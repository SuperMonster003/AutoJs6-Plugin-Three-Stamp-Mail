package io.github.supermonster003.autojs6.plugin.three.stamp.mail

import android.content.Context
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import org.autojs.plugin.common.api.AutoJs6HostSettingsContract

internal enum class AutoJs6HostAvailability {
    AVAILABLE,
    NOT_INSTALLED,
    DISABLED,
    CONTRACT_UNAVAILABLE,
}

internal enum class AutoJs6DarkModePolicy {
    FOLLOW_SYSTEM,
    LIGHT,
    DARK,
}

internal data class AutoJs6HostSettingsSnapshot(
    val hostVersionCode: Long,
    val hostVersionName: String,
    val themeColorPrimary: Int,
    val themeColorPrimaryDark: Int,
    val themeColorAccent: Int,
    val darkModePolicy: AutoJs6DarkModePolicy,
    val darkModeActive: Boolean,
    val languageTag: String,
    val resolvedLanguageTag: String,
)

internal data class AutoJs6HostSettingsResult(
    val availability: AutoJs6HostAvailability,
    val snapshot: AutoJs6HostSettingsSnapshot? = null,
) {
    init {
        require((availability == AutoJs6HostAvailability.AVAILABLE) == (snapshot != null))
    }

    val selectable: Boolean
        get() = availability == AutoJs6HostAvailability.AVAILABLE

    val definitiveAbsence: Boolean
        get() = availability == AutoJs6HostAvailability.NOT_INSTALLED ||
            availability == AutoJs6HostAvailability.DISABLED
}

/**
 * The last host snapshot stored for the next process: a cache, not a user choice, so neither a
 * settings export nor a backup lists it. Pure JVM apart from the preferences.
 */
internal object AutoJs6HostSettingsCopy {
    const val FILE = "host-appearance"
    private const val KEY_VERSION_CODE = "versionCode"
    private const val KEY_VERSION_NAME = "versionName"
    private const val KEY_PRIMARY = "primary"
    private const val KEY_PRIMARY_DARK = "primaryDark"
    private const val KEY_ACCENT = "accent"
    private const val KEY_DARK_MODE_POLICY = "darkModePolicy"
    private const val KEY_DARK = "dark"
    private const val KEY_LANGUAGE = "language"
    private const val KEY_RESOLVED_LANGUAGE = "resolvedLanguage"

    /** The preference entries of [snapshot]: Long, Int, Boolean or String values. */
    fun entries(snapshot: AutoJs6HostSettingsSnapshot): Map<String, Any> = linkedMapOf(
        KEY_VERSION_CODE to snapshot.hostVersionCode,
        KEY_VERSION_NAME to snapshot.hostVersionName,
        KEY_PRIMARY to snapshot.themeColorPrimary,
        KEY_PRIMARY_DARK to snapshot.themeColorPrimaryDark,
        KEY_ACCENT to snapshot.themeColorAccent,
        KEY_DARK_MODE_POLICY to snapshot.darkModePolicy.name,
        KEY_DARK to snapshot.darkModeActive,
        KEY_LANGUAGE to snapshot.languageTag,
        KEY_RESOLVED_LANGUAGE to snapshot.resolvedLanguageTag,
    )

    /** The stored copy, or null when a part is missing or malformed. */
    fun fromStored(values: Map<String, *>): AutoJs6HostSettingsSnapshot? {
        val policy = (values[KEY_DARK_MODE_POLICY] as? String)
            ?.let { name -> AutoJs6DarkModePolicy.entries.firstOrNull { it.name == name } } ?: return null
        return AutoJs6HostSettingsSnapshot(
            hostVersionCode = values[KEY_VERSION_CODE] as? Long ?: return null,
            hostVersionName = values[KEY_VERSION_NAME] as? String ?: return null,
            themeColorPrimary = values[KEY_PRIMARY] as? Int ?: return null,
            themeColorPrimaryDark = values[KEY_PRIMARY_DARK] as? Int ?: return null,
            themeColorAccent = values[KEY_ACCENT] as? Int ?: return null,
            darkModePolicy = policy,
            darkModeActive = values[KEY_DARK] as? Boolean ?: return null,
            languageTag = values[KEY_LANGUAGE] as? String ?: return null,
            resolvedLanguageTag = values[KEY_RESOLVED_LANGUAGE] as? String ?: return null,
        )
    }

    fun load(context: Context): AutoJs6HostSettingsSnapshot? =
        runCatching { fromStored(preferences(context).all) }.getOrNull()

    /** Stores [snapshot]; null clears the copy, so a missing host falls back to the system. */
    fun store(context: Context, snapshot: AutoJs6HostSettingsSnapshot?) {
        val editor = preferences(context).edit().clear()
        snapshot?.let(::entries)?.forEach { (key, value) ->
            when (value) {
                is Long -> editor.putLong(key, value)
                is Int -> editor.putInt(key, value)
                is Boolean -> editor.putBoolean(key, value)
                else -> editor.putString(key, value.toString())
            }
        }
        editor.apply()
    }

    private fun preferences(context: Context) =
        (context.applicationContext ?: context).getSharedPreferences(FILE, Context.MODE_PRIVATE)
}

/** Client for AutoJs6's versioned, read-only official-plugin settings contract. */
internal object AutoJs6HostSettingsClient {
    private val settingsUri = Uri.parse(AutoJs6HostSettingsContract.CONTENT_URI)

    private val worker = java.util.concurrent.Executors.newSingleThreadExecutor { Thread(it, "host-appearance") }
    private val main = android.os.Handler(android.os.Looper.getMainLooper())
    private val listeners = java.util.concurrent.CopyOnWriteArraySet<() -> Unit>()
    private val lock = Any()
    @Volatile private var cached: AutoJs6HostSettingsResult? = null

    /** Replaced by instrumentation only. */
    @Volatile internal var reader: (Context) -> AutoJs6HostSettingsResult = ::queryBlocking
    private var inFlight = false
    private var again = false
    private var generation = 0L
    private var lastCompleted = 0L
    private val completions = mutableListOf<() -> Unit>()

    /** Cache-only on the calling thread. Package lookup, acquisition and Binder IPC run on worker. */
    fun query(context: Context): AutoJs6HostSettingsResult {
        refresh(context)
        return current(context)
    }

    /**
     * Before the first read of a process this is the copy the previous process stored, so a cold
     * start draws its first frame in the last AutoJs6 language, night mode and theme and the read
     * only recreates the screen when AutoJs6 changed meanwhile.
     */
    private fun current(context: Context): AutoJs6HostSettingsResult = cached ?: synchronized(lock) {
        cached ?: AutoJs6HostSettingsCopy.load(context).let { copy ->
            if (copy == null) AutoJs6HostSettingsResult(AutoJs6HostAvailability.CONTRACT_UNAVAILABLE)
            else AutoJs6HostSettingsResult(AutoJs6HostAvailability.AVAILABLE, copy)
        }.also { cached = it }
    }

    fun addListener(listener: () -> Unit) { listeners += listener }
    fun removeListener(listener: () -> Unit) { listeners -= listener }

    fun refresh(context: Context, force: Boolean = false, onComplete: (() -> Unit)? = null) {
        val app = context.applicationContext
        val request = synchronized(lock) {
            if (inFlight) {
                onComplete?.let(completions::add)
                if (force) { generation++; again = true }
                return
            }
            if (!force && android.os.SystemClock.elapsedRealtime() - lastCompleted < 1_000L) {
                onComplete?.let { main.post(it) }
                return
            }
            onComplete?.let(completions::add)
            inFlight = true
            ++generation
        }
        worker.execute {
            val previous = current(app)
            val fresh = runCatching { reader(app) }.getOrElse {
                AutoJs6HostSettingsResult(AutoJs6HostAvailability.CONTRACT_UNAVAILABLE)
            }
            var changed = false
            val callbacks = mutableListOf<() -> Unit>()
            val repeat = synchronized(lock) {
                if (request == generation) {
                    changed = previous != fresh
                    cached = fresh // An unavailable host clears the prior snapshot; never overwrite local choices.
                    if (changed) AutoJs6HostSettingsCopy.store(app, fresh.snapshot)
                    callbacks += completions
                    completions.clear()
                }
                lastCompleted = android.os.SystemClock.elapsedRealtime()
                inFlight = false
                again.also { again = false }
            }
            main.post {
                if (changed) listeners.forEach { it() }
                callbacks.forEach { it() }
            }
            if (repeat) refresh(app, force = true)
        }
    }

    @androidx.annotation.WorkerThread
    private fun queryBlocking(context: Context): AutoJs6HostSettingsResult {
        check(android.os.Looper.myLooper() != android.os.Looper.getMainLooper()) { "Host appearance IPC must not run on the UI thread" }
        val installed = inspectHostPackage(context)
        if (installed != AutoJs6HostAvailability.AVAILABLE) {
            return AutoJs6HostSettingsResult(installed)
        }
        val bundle = runCatching {
            context.contentResolver.call(
                settingsUri,
                AutoJs6HostSettingsContract.METHOD_GET_SETTINGS,
                null,
                null,
            )
        }.getOrNull() ?: return AutoJs6HostSettingsResult(
            AutoJs6HostAvailability.CONTRACT_UNAVAILABLE,
        )
        val snapshot = runCatching {
            require(
                bundle.getInt(AutoJs6HostSettingsContract.KEY_PROTOCOL_VERSION, 0) ==
                    AutoJs6HostSettingsContract.PROTOCOL_VERSION,
            )
            require(
                bundle.getString(AutoJs6HostSettingsContract.KEY_HOST_PACKAGE_NAME) ==
                    AutoJs6HostSettingsContract.HOST_PACKAGE_NAME,
            )
            require(bundle.containsKey(AutoJs6HostSettingsContract.KEY_THEME_COLOR_PRIMARY))
            require(bundle.containsKey(AutoJs6HostSettingsContract.KEY_THEME_COLOR_PRIMARY_DARK))
            require(bundle.containsKey(AutoJs6HostSettingsContract.KEY_THEME_COLOR_ACCENT))
            AutoJs6HostSettingsSnapshot(
                hostVersionCode = bundle.getLong(
                    AutoJs6HostSettingsContract.KEY_HOST_VERSION_CODE,
                    0L,
                ),
                hostVersionName = bundle.getString(
                    AutoJs6HostSettingsContract.KEY_HOST_VERSION_NAME,
                ).orEmpty(),
                themeColorPrimary = bundle.getInt(
                    AutoJs6HostSettingsContract.KEY_THEME_COLOR_PRIMARY,
                ),
                themeColorPrimaryDark = bundle.getInt(
                    AutoJs6HostSettingsContract.KEY_THEME_COLOR_PRIMARY_DARK,
                ),
                themeColorAccent = bundle.getInt(
                    AutoJs6HostSettingsContract.KEY_THEME_COLOR_ACCENT,
                ),
                darkModePolicy = AutoJs6DarkModePolicy.valueOf(
                    bundle.getString(AutoJs6HostSettingsContract.KEY_DARK_MODE_POLICY).orEmpty(),
                ),
                darkModeActive = bundle.getBoolean(
                    AutoJs6HostSettingsContract.KEY_DARK_MODE_ACTIVE,
                ),
                languageTag = bundle.getString(
                    AutoJs6HostSettingsContract.KEY_LANGUAGE_TAG,
                ).orEmpty(),
                resolvedLanguageTag = bundle.getString(
                    AutoJs6HostSettingsContract.KEY_RESOLVED_LANGUAGE_TAG,
                ).orEmpty(),
            )
        }.getOrNull() ?: return AutoJs6HostSettingsResult(
            AutoJs6HostAvailability.CONTRACT_UNAVAILABLE,
        )
        return AutoJs6HostSettingsResult(AutoJs6HostAvailability.AVAILABLE, snapshot)
    }

    private fun inspectHostPackage(context: Context): AutoJs6HostAvailability {
        val packageManager = context.packageManager
        val applicationInfo = runCatching {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                packageManager.getApplicationInfo(
                    AutoJs6HostSettingsContract.HOST_PACKAGE_NAME,
                    PackageManager.ApplicationInfoFlags.of(
                        PackageManager.MATCH_DISABLED_COMPONENTS.toLong(),
                    ),
                )
            } else {
                @Suppress("DEPRECATION")
                packageManager.getApplicationInfo(
                    AutoJs6HostSettingsContract.HOST_PACKAGE_NAME,
                    PackageManager.MATCH_DISABLED_COMPONENTS,
                )
            }
        }.getOrNull() ?: return AutoJs6HostAvailability.NOT_INSTALLED
        val enabled = when (
            packageManager.getApplicationEnabledSetting(
                AutoJs6HostSettingsContract.HOST_PACKAGE_NAME,
            )
        ) {
            PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
            PackageManager.COMPONENT_ENABLED_STATE_DISABLED_UNTIL_USED,
            PackageManager.COMPONENT_ENABLED_STATE_DISABLED_USER,
            -> false
            PackageManager.COMPONENT_ENABLED_STATE_ENABLED -> true
            else -> applicationInfo.enabled
        }
        return if (enabled) AutoJs6HostAvailability.AVAILABLE else AutoJs6HostAvailability.DISABLED
    }
}
