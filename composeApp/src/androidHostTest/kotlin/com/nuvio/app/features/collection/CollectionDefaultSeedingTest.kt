package com.nuvio.app.features.collection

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
import kotlin.test.assertTrue

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34], application = Application::class)
class CollectionDefaultSeedingTest {
    private lateinit var preferences: SharedPreferences

    @BeforeTest
    fun setup() {
        val context = RuntimeEnvironment.getApplication()
        preferences = context.getSharedPreferences("nuvio_collections", Context.MODE_PRIVATE)
        preferences.edit().clear().commit()
        CollectionStorage.initialize(context)
        CollectionMobileSettingsStorage.initialize(context)
        PlatformLocalAccountDataCleaner.initialize(context)
        CollectionRepository.clearLocalState()
        CollectionMobileSettingsRepository.clearLocalState()
    }

    @AfterTest
    fun tearDown() {
        CollectionRepository.clearLocalState()
        CollectionMobileSettingsRepository.clearLocalState()
        preferences.edit().clear().commit()
    }

    @Test
    fun `first initialization seeds starter collection and respects user deletion`() {
        CollectionRepository.initialize()

        val initial = CollectionRepository.collections.value
        assertEquals(listOf(DefaultCollections.STARTER_COLLECTION_ID), initial.map { it.id })
        assertTrue(CollectionStorage.hasSeededDefaultCollections())

        CollectionRepository.removeCollection(DefaultCollections.STARTER_COLLECTION_ID)
        assertTrue(CollectionRepository.collections.value.isEmpty())

        CollectionRepository.clearLocalState()
        CollectionRepository.initialize()
        assertTrue(CollectionRepository.collections.value.isEmpty())

        PlatformLocalAccountDataCleaner.wipe()
        CollectionRepository.clearLocalState()
        CollectionRepository.initialize()
        assertEquals(
            listOf(DefaultCollections.STARTER_COLLECTION_ID),
            CollectionRepository.collections.value.map { it.id },
        )
    }
}

