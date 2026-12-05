package com.nuvio.app.features.addons

internal suspend fun fetchAddonResponseText(
    url: String,
    forceRefresh: Boolean = false,
): String = when {
    BuiltInOpenCinemaAddon.handles(url) -> BuiltInOpenCinemaAddon.resolve(url)
    forceRefresh -> httpGetTextWithHeaders(
        url = url,
        headers = mapOf("Cache-Control" to "no-cache"),
    )
    else -> httpGetText(url)
}
