package com.nuvio.app.features.addons

import android.app.Application
import android.content.Context
import android.content.SharedPreferences
import com.nuvio.app.core.storage.PlatformLocalAccountDataCleaner
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34], application = Application::class)
class AddonDefaultSeedingTest {
    private lateinit var preferences: SharedPreferences

    @BeforeTest
    fun setup() {
        val context = RuntimeEnvironment.getApplication()
        preferences = context.getSharedPreferences("nuvio_addons", Context.MODE_PRIVATE)
        preferences.edit().clear().commit()
        AddonStorage.initialize(context)
        PlatformLocalAccountDataCleaner.initialize(context)
        AddonRepository.clearLocalState()
    }

    @AfterTest
    fun tearDown() {
        AddonRepository.clearLocalState()
        preferences.edit().clear().commit()
    }

    @Test
    fun `first initialization seeds default addons and respects user removal or disable`() {
        AddonRepository.initialize()

        val initial = AddonRepository.uiState.value.addons
        assertEquals(DefaultAddons.manifestUrls, initial.map { it.manifestUrl })
        assertTrue(AddonStorage.hasSeededDefaultAddons(1))

        // Disable one default addon and remove another
        AddonRepository.setAddonEnabled(DefaultAddons.WATCHHUB_MANIFEST_URL, false)
        AddonRepository.removeAddon(DefaultAddons.YOUTUBE_CHANNELS_MANIFEST_URL)

        // Simulate app restart
        AddonRepository.clearLocalState()
        AddonRepository.initialize()

        val afterRestart = AddonRepository.uiState.value.addons
        assertFalse(afterRestart.any { it.manifestUrl == DefaultAddons.YOUTUBE_CHANNELS_MANIFEST_URL })
        assertEquals(
            false,
            afterRestart.firstOrNull { it.manifestUrl == DefaultAddons.WATCHHUB_MANIFEST_URL }?.enabled,
        )
    }

    @Test
    fun `removing all addons keeps them removed across restarts until account wipe`() {
        AddonRepository.initialize()

        DefaultAddons.manifestUrls.forEach { url ->
            AddonRepository.removeAddon(url)
        }
        assertTrue(AddonRepository.uiState.value.addons.isEmpty())

        AddonRepository.clearLocalState()
        AddonRepository.initialize()
        assertTrue(AddonRepository.uiState.value.addons.isEmpty())

        PlatformLocalAccountDataCleaner.wipe()
        AddonRepository.clearLocalState()
        AddonRepository.initialize()
        assertEquals(DefaultAddons.manifestUrls, AddonRepository.uiState.value.addons.map { it.manifestUrl })
    }
}

