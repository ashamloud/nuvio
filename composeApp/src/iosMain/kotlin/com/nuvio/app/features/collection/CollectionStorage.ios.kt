package com.nuvio.app.features.collection

import com.nuvio.app.core.storage.ProfileScopedKey
import platform.Foundation.NSUserDefaults

actual object CollectionStorage {
    private const val payloadKey = "collections_payload"
    private const val defaultSeededKey = "default_collections_seeded"

    actual fun loadPayload(): String? =
        NSUserDefaults.standardUserDefaults.stringForKey(ProfileScopedKey.of(payloadKey))

    actual fun savePayload(payload: String) {
        NSUserDefaults.standardUserDefaults.setObject(payload, forKey = ProfileScopedKey.of(payloadKey))
    }

    actual fun hasSeededDefaultCollections(): Boolean =
        NSUserDefaults.standardUserDefaults.boolForKey(ProfileScopedKey.of(defaultSeededKey))

    actual fun markDefaultCollectionsSeeded() {
        NSUserDefaults.standardUserDefaults.setBool(true, forKey = ProfileScopedKey.of(defaultSeededKey))
    }
}
