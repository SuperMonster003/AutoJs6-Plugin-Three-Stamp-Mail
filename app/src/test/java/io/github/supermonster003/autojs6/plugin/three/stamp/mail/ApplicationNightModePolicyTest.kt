package io.github.supermonster003.autojs6.plugin.three.stamp.mail

import android.app.UiModeManager
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ApplicationNightModePolicyTest {
    @Test
    fun aFixedChoiceAndFollowingTheSystemDoNotDependOnAutoJs6() {
        val absent = AutoJs6HostAvailability.entries.filter { it != AutoJs6HostAvailability.AVAILABLE }
        (AutoJs6DarkModePolicy.entries.map(::host) + absent.map { AutoJs6HostSettingsResult(it) } + null).forEach { host ->
            assertEquals(UiModeManager.MODE_NIGHT_YES, ApplicationNightModePolicy.mode(AppDarkMode.DARK, host))
            assertEquals(UiModeManager.MODE_NIGHT_NO, ApplicationNightModePolicy.mode(AppDarkMode.LIGHT, host))
            assertEquals(UiModeManager.MODE_NIGHT_AUTO, ApplicationNightModePolicy.mode(AppDarkMode.FOLLOW_SYSTEM, host))
        }
    }

    @Test
    fun followingAutoJs6RecordsItsPolicy() {
        assertEquals(UiModeManager.MODE_NIGHT_YES, follow(host(AutoJs6DarkModePolicy.DARK)))
        assertEquals(UiModeManager.MODE_NIGHT_NO, follow(host(AutoJs6DarkModePolicy.LIGHT)))
        assertEquals(UiModeManager.MODE_NIGHT_AUTO, follow(host(AutoJs6DarkModePolicy.FOLLOW_SYSTEM)))
    }

    @Test
    fun anAutoJs6ThatIsNotReadableForNowKeepsTheRecordedMode() {
        assertNull(follow(null))
        assertNull(follow(AutoJs6HostSettingsResult(AutoJs6HostAvailability.CONTRACT_UNAVAILABLE)))
    }

    @Test
    fun aMissingOrDisabledAutoJs6IsAutomatic() {
        assertEquals(UiModeManager.MODE_NIGHT_AUTO, follow(AutoJs6HostSettingsResult(AutoJs6HostAvailability.NOT_INSTALLED)))
        assertEquals(UiModeManager.MODE_NIGHT_AUTO, follow(AutoJs6HostSettingsResult(AutoJs6HostAvailability.DISABLED)))
    }

    private fun follow(host: AutoJs6HostSettingsResult?) = ApplicationNightModePolicy.mode(AppDarkMode.FOLLOW_AUTOJS6, host)

    /** The active night mode is the opposite of the policy: only the policy may decide. */
    private fun host(policy: AutoJs6DarkModePolicy) = AutoJs6HostSettingsResult(
        AutoJs6HostAvailability.AVAILABLE,
        AutoJs6HostSettingsSnapshot(1L, "1", -1, -1, -1, policy, policy != AutoJs6DarkModePolicy.DARK, "en", "en"),
    )
}
