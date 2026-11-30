package io.github.supermonster003.autojs6.plugin.three.stamp.mail

import android.app.UiModeManager
import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.os.Build
import android.os.SystemClock
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit

/**
 * The night mode recorded with the system on API 31+ and the host copy of the next process. AutoJs6
 * is replaced at the reader of the client; the appearance and the copy are put back afterwards.
 * The cases that end in following the system matter in a process that started under a recorded
 * mode: run `-e held DARK|LIGHT -e class ...#hold` before each of them, in its own process.
 */
@RunWith(AndroidJUnit4::class)
class ApplicationNightModeDeviceTest {
    private val context: Context = InstrumentationRegistry.getInstrumentation().targetContext
    private val held = InstrumentationRegistry.getArguments().getString("held")
    private val store = ApplicationSettingsStore(context)
    private lateinit var before: ApplicationSettings
    private lateinit var reader: (Context) -> AutoJs6HostSettingsResult
    private lateinit var initial: AutoJs6HostSettingsResult

    @Before
    fun remember() {
        assumeTrue("UiModeManager.setApplicationNightMode needs API 31", Build.VERSION.SDK_INT >= Build.VERSION_CODES.S)
        before = store.load()
        reader = AutoJs6HostSettingsClient.reader
        val copy = AutoJs6HostSettingsCopy.load(context)
        initial = if (copy == null) AutoJs6HostSettingsResult(AutoJs6HostAvailability.CONTRACT_UNAVAILABLE) else AutoJs6HostSettingsResult(AutoJs6HostAvailability.AVAILABLE, copy)
        AutoJs6HostSettingsClient.reader = { initial }
    }

    @After
    fun restore() {
        if (!::before.isInitialized || held != null) return
        AutoJs6HostSettingsClient.reader = { initial }
        store.save(before)
        refreshHost()
        openSettings()
        AutoJs6HostSettingsClient.reader = reader
    }

    @Test
    fun theChosenModeAndFollowingTheSystemAreRecorded() {
        assumeTrue(held == null)
        choose(AppDarkMode.DARK)
        assertTrue(openSettings())
        assertEquals(UiModeManager.MODE_NIGHT_YES, ApplicationNightModeSync.appliedForTest)

        choose(AppDarkMode.LIGHT)
        assertFalse(openSettings())
        assertEquals(UiModeManager.MODE_NIGHT_NO, ApplicationNightModeSync.appliedForTest)

        choose(AppDarkMode.FOLLOW_SYSTEM)
        assertSystem(openSettings())
        assertEquals(UiModeManager.MODE_NIGHT_AUTO, ApplicationNightModeSync.appliedForTest)
    }

    @Test
    fun followingAutoJs6RecordsItsPolicyAndKeepsItWhileItIsNotReadable() {
        assumeTrue(held == null)
        choose(AppDarkMode.FOLLOW_AUTOJS6)
        host(AutoJs6DarkModePolicy.DARK)
        assertTrue(openSettings())
        assertEquals(UiModeManager.MODE_NIGHT_YES, ApplicationNightModeSync.appliedForTest)
        assertEquals(AutoJs6DarkModePolicy.DARK, AutoJs6HostSettingsCopy.load(context)?.darkModePolicy)

        AutoJs6HostSettingsClient.reader = { AutoJs6HostSettingsResult(AutoJs6HostAvailability.CONTRACT_UNAVAILABLE) }
        refreshHost()
        assertNull(AutoJs6HostSettingsCopy.load(context))
        openSettings()
        assertEquals(UiModeManager.MODE_NIGHT_YES, ApplicationNightModeSync.appliedForTest)

        host(AutoJs6DarkModePolicy.LIGHT)
        assertFalse(openSettings())
        assertEquals(UiModeManager.MODE_NIGHT_NO, ApplicationNightModeSync.appliedForTest)

        host(AutoJs6DarkModePolicy.FOLLOW_SYSTEM)
        assertSystem(openSettings())
        assertEquals(UiModeManager.MODE_NIGHT_AUTO, ApplicationNightModeSync.appliedForTest)
    }

    @Test
    fun aHostThatChangedSinceTheLastReadIsFollowed() {
        assumeTrue(held == null)
        choose(AppDarkMode.FOLLOW_AUTOJS6)
        host(AutoJs6DarkModePolicy.DARK)
        assertFalse(openSettings { AutoJs6HostSettingsClient.reader = { result(AutoJs6DarkModePolicy.LIGHT) }; refreshHost(wait = false) })
        assertEquals(UiModeManager.MODE_NIGHT_NO, ApplicationNightModeSync.appliedForTest)
        assertEquals(AutoJs6DarkModePolicy.LIGHT, AutoJs6HostSettingsCopy.load(context)?.darkModePolicy)
    }

    @Test
    fun choosingToFollowTheSystemInTheSettingsDrawsTheSystem() {
        assumeTrue(held == null)
        // Starts as the process was left by hold(): drawn in the recorded mode.
        assertSystem(openSettings { choose(AppDarkMode.FOLLOW_SYSTEM); it.recreate() })
        assertEquals(UiModeManager.MODE_NIGHT_AUTO, ApplicationNightModeSync.appliedForTest)
        assertFalse(ApplicationNightModeSync.pending(context))
    }

    @Test
    fun aHostThatBeginsToFollowTheSystemDrawsTheSystem() {
        assumeTrue(held == null)
        AutoJs6HostSettingsClient.reader = { result(AutoJs6DarkModePolicy.FOLLOW_SYSTEM) }
        choose(AppDarkMode.FOLLOW_AUTOJS6)
        assertSystem(openSettings())
        assertEquals(UiModeManager.MODE_NIGHT_AUTO, ApplicationNightModeSync.appliedForTest)
        assertFalse(ApplicationNightModeSync.pending(context))
    }

    /** Records [held] as the policy of AutoJs6 for the next process (device scripts only). */
    @Test
    fun hold() {
        assumeTrue("only with -e held", held != null)
        val policy = AutoJs6DarkModePolicy.valueOf(checkNotNull(held))
        choose(AppDarkMode.FOLLOW_AUTOJS6)
        host(policy)
        assertEquals(policy == AutoJs6DarkModePolicy.DARK, openSettings())
    }

    private fun choose(darkMode: AppDarkMode) {
        store.save(store.load().copy(darkMode = darkMode))
    }

    private fun host(policy: AutoJs6DarkModePolicy) {
        AutoJs6HostSettingsClient.reader = { result(policy) }
        refreshHost()
    }

    private fun result(policy: AutoJs6DarkModePolicy) = AutoJs6HostSettingsResult(
        AutoJs6HostAvailability.AVAILABLE,
        AutoJs6HostSettingsSnapshot(
            6641L, "6.8.0", -8_531, -8_531, -8_531, policy, policy == AutoJs6DarkModePolicy.DARK, "en", "en",
        ),
    )

    private fun refreshHost(wait: Boolean = true) {
        val done = CountDownLatch(1)
        AutoJs6HostSettingsClient.refresh(context, force = true) { done.countDown() }
        if (wait) assertTrue(done.await(15, TimeUnit.SECONDS))
    }

    private fun assertSystem(dark: Boolean) {
        // Automatic schedules depend on the time of day; only the fixed system modes are compared.
        when (context.getSystemService(UiModeManager::class.java).nightMode) {
            UiModeManager.MODE_NIGHT_YES -> assertTrue("system dark", dark)
            UiModeManager.MODE_NIGHT_NO -> assertFalse("system light", dark)
            else -> Unit
        }
    }

    /** Opens the settings, lets the host refresh settle, runs [change]; whether the screen is drawn dark. */
    private fun openSettings(change: ((AppSettingsActivity) -> Unit)? = null): Boolean {
        var dark = false
        ActivityScenario.launch<AppSettingsActivity>(Intent(context, AppSettingsActivity::class.java)).use { scenario ->
            SystemClock.sleep(SETTLE_MILLIS)
            if (change != null) {
                scenario.onActivity(change)
                SystemClock.sleep(2 * SETTLE_MILLIS)
            }
            scenario.onActivity { activity ->
                dark = activity.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK == Configuration.UI_MODE_NIGHT_YES
                assertEquals(
                    "the palette follows the configuration",
                    dark,
                    AppColorPolicy.luminance(activity.appPalette.windowBackground) < 0.5,
                )
            }
        }
        return dark
    }

    private companion object {
        const val SETTLE_MILLIS = 1_500L
    }
}
