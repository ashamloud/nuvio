package com.nuvio.app.features.addons

/**
 * Ordered list of official and built-in media add-ons preinstalled once per profile
 * on first launch. Users can disable, reorder, or remove any of them from Settings.
 */
internal object DefaultAddons {
    const val CINEMETA_MANIFEST_URL = "https://v3-cinemeta.strem.io/manifest.json"
    const val OPENSUBTITLES_V3_MANIFEST_URL = "https://opensubtitles-v3.strem.io/manifest.json"
    const val YOUTUBE_CHANNELS_MANIFEST_URL = "https://v3-channels.strem.io/manifest.json"
    const val WATCHHUB_MANIFEST_URL = "https://watchhub.strem.io/manifest.json"

    val manifestUrls: List<String> = listOf(
        CINEMETA_MANIFEST_URL,
        BuiltInOpenCinemaAddon.MANIFEST_URL,
        OPENSUBTITLES_V3_MANIFEST_URL,
        YOUTUBE_CHANNELS_MANIFEST_URL,
        WATCHHUB_MANIFEST_URL,
    )
}

