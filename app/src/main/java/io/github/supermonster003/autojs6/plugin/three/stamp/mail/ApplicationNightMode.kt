package io.github.supermonster003.autojs6.plugin.three.stamp.mail

import android.app.UiModeManager
import android.content.Context
import android.os.Build

/**
 * The night mode handed to the system on API 31+: the system keeps it per package and draws the
 * starting window of the next cold start with it, so the splash screen looks like the screens
 * instead of the system.
 */
internal object ApplicationNightModePolicy {
    /**
     * A [UiModeManager] `MODE_NIGHT_*` value, or null to keep the recorded one: following AutoJs6
     * whose settings are not known for now must not reset the recorded mode to the system's.
     * AutoJs6 following the system is recorded as automatic, never as its current night mode: a
     * recorded yes or no hides the system's from the next process.
     */
    fun mode(darkMode: AppDarkMode, host: AutoJs6HostSettingsResult?): Int? = when (darkMode) {
        AppDarkMode.DARK -> UiModeManager.MODE_NIGHT_YES
        AppDarkMode.LIGHT -> UiModeManager.MODE_NIGHT_NO
        AppDarkMode.FOLLOW_SYSTEM -> UiModeManager.MODE_NIGHT_AUTO
        AppDarkMode.FOLLOW_AUTOJS6 -> when (host?.snapshot?.darkModePolicy) {
            AutoJs6DarkModePolicy.DARK -> UiModeManager.MODE_NIGHT_YES
            AutoJs6DarkModePolicy.LIGHT -> UiModeManager.MODE_NIGHT_NO
            AutoJs6DarkModePolicy.FOLLOW_SYSTEM -> UiModeManager.MODE_NIGHT_AUTO
            null -> if (host?.definitiveAbsence == true) UiModeManager.MODE_NIGHT_AUTO else null
        }
    }
}

internal object ApplicationNightModeSync {
    @Volatile
    private var applied: Int? = null

    /** The mode last handed to the system by this process; null before the first one. */
    internal val appliedForTest: Int?
        get() = applied

    /**
     * Records the night mode of the screens with the system, once per process and on every change.
     * An unchanged mode is not sent again; a changed one makes the system relaunch the screens like
     * any other night mode change.
     */
    fun sync(context: Context) {
        val mode = mode(context)
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S || mode == null || mode == applied) return
        val manager = context.getSystemService(UiModeManager::class.java) ?: return
        runCatching { manager.setApplicationNightMode(mode) }
        applied = mode
    }

    /** Whether [sync] would record another mode. */
    fun pending(context: Context): Boolean = mode(context).let { it != null && it != applied }

    private fun mode(context: Context): Int? {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) return null
        val resolved = ApplicationSettingsResolver.resolve(context)
        return ApplicationNightModePolicy.mode(resolved.settings.darkMode, resolved.hostResult)
    }
}
