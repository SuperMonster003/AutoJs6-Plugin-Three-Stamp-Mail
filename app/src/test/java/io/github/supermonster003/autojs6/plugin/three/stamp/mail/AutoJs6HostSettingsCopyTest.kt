package io.github.supermonster003.autojs6.plugin.three.stamp.mail

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class AutoJs6HostSettingsCopyTest {
    private val snapshot = AutoJs6HostSettingsSnapshot(
        6641L, "6.8.0", -8_531, -16_777_216, -14_575_885, AutoJs6DarkModePolicy.DARK, true, "auto", "zh-Hans",
    )

    @Test
    fun aCompleteCopySurvivesTheRoundTrip() {
        AutoJs6DarkModePolicy.entries.forEach { policy ->
            val stored = snapshot.copy(darkModePolicy = policy)
            assertEquals(stored, AutoJs6HostSettingsCopy.fromStored(AutoJs6HostSettingsCopy.entries(stored)))
        }
    }

    @Test
    fun aMissingPartIsNoCopy() {
        val entries = AutoJs6HostSettingsCopy.entries(snapshot)
        assertEquals(9, entries.size)
        entries.keys.forEach { key -> assertNull(key, AutoJs6HostSettingsCopy.fromStored(entries - key)) }
        assertNull(AutoJs6HostSettingsCopy.fromStored(emptyMap<String, Any>()))
    }

    @Test
    fun aPartOfAnotherTypeIsNoCopy() {
        val entries = AutoJs6HostSettingsCopy.entries(snapshot)
        entries.keys.forEach { key ->
            assertNull(key, AutoJs6HostSettingsCopy.fromStored(entries + (key to setOf("other"))))
        }
        assertNull(AutoJs6HostSettingsCopy.fromStored(entries + ("darkModePolicy" to "SEPIA")))
    }
}
