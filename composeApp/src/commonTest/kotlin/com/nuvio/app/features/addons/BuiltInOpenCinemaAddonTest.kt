package com.nuvio.app.features.addons

import com.nuvio.app.features.details.MetaDetailsParser
import com.nuvio.app.features.home.HomeCatalogParser
import com.nuvio.app.features.streams.StreamParser
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class BuiltInOpenCinemaAddonTest {

    @Test
    fun `manifest parses cleanly with movie and series catalogs`() {
        val manifest = AddonManifestParser.parse(
            manifestUrl = BuiltInOpenCinemaAddon.MANIFEST_URL,
            payload = BuiltInOpenCinemaAddon.resolve(BuiltInOpenCinemaAddon.MANIFEST_URL),
        )

        assertEquals("com.nuvio.opencinema", manifest.id)
        assertEquals("Open Cinema", manifest.name)
        assertTrue(manifest.resources.any { it.name == "catalog" && "movie" in it.types && "series" in it.types })
        assertTrue(manifest.catalogs.any { it.type == "movie" && it.id == "open_cinema" })
        assertTrue(manifest.catalogs.any { it.type == "movie" && it.id == "open_cinema_classics" })
        assertTrue(manifest.catalogs.any { it.type == "series" && it.id == "open_cinema_series" })
        assertTrue(manifest.supportsResource("meta", "movie", "tt1254207"))
        assertTrue(manifest.supportsResource("meta", "series", "nuvio_open:superman_1941"))
        assertTrue(manifest.supportsResource("stream", "movie", "tt1254207"))
        assertTrue(manifest.supportsResource("stream", "series", "nuvio_open:superman_1941:1:1"))
        assertEquals(3, manifest.catalogs.size)
    }

    @Test
    fun `movie catalogs support filtering by genre search and skip`() {
        val openMovies = HomeCatalogParser.parseCatalog(
            BuiltInOpenCinemaAddon.resolve("${BuiltInOpenCinemaAddon.SCHEME_PREFIX}/catalog/movie/open_cinema.json"),
        )
        assertEquals(4, openMovies.size)

        val classics = HomeCatalogParser.parseCatalog(
            BuiltInOpenCinemaAddon.resolve("${BuiltInOpenCinemaAddon.SCHEME_PREFIX}/catalog/movie/open_cinema_classics.json"),
        )
        assertEquals(6, classics.size)

        val sciFi = HomeCatalogParser.parseCatalog(
            BuiltInOpenCinemaAddon.resolve("${BuiltInOpenCinemaAddon.SCHEME_PREFIX}/catalog/movie/open_cinema/genre=Sci-Fi.json"),
        )
        assertEquals(setOf("tt2285752", "tt0807840"), sciFi.map { it.id }.toSet())

        val search = HomeCatalogParser.parseCatalog(
            BuiltInOpenCinemaAddon.resolve("${BuiltInOpenCinemaAddon.SCHEME_PREFIX}/catalog/movie/open_cinema/search=nosferatu.json"),
        )
        assertEquals(listOf("tt0013442"), search.map { it.id })

        val skipped = HomeCatalogParser.parseCatalog(
            BuiltInOpenCinemaAddon.resolve("${BuiltInOpenCinemaAddon.SCHEME_PREFIX}/catalog/movie/open_cinema_classics/skip=6.json"),
        )
        assertTrue(skipped.isEmpty())
    }

    @Test
    fun `series catalog meta and episode streams resolve cleanly`() {
        val series = HomeCatalogParser.parseCatalog(
            BuiltInOpenCinemaAddon.resolve("${BuiltInOpenCinemaAddon.SCHEME_PREFIX}/catalog/series/open_cinema_series.json"),
        )
        assertEquals(listOf("nuvio_open:superman_1941"), series.map { it.id })

        val seriesMeta = MetaDetailsParser.parse(
            BuiltInOpenCinemaAddon.resolve("${BuiltInOpenCinemaAddon.SCHEME_PREFIX}/meta/series/nuvio_open%3Asuperman_1941.json"),
        )
        assertEquals("Superman (Fleischer Studios)", seriesMeta.name)
        assertEquals(17, seriesMeta.videos.size)
        assertEquals("The Mad Scientist", seriesMeta.videos.first().title)

        val ep1Streams = StreamParser.parse(
            payload = BuiltInOpenCinemaAddon.resolve("${BuiltInOpenCinemaAddon.SCHEME_PREFIX}/stream/series/nuvio_open%3Asuperman_1941%3A1%3A1.json"),
            addonName = "Open Cinema",
            addonId = "com.nuvio.opencinema",
        )
        assertEquals(1, ep1Streams.size)
        assertTrue(ep1Streams.first().url?.endsWith(".mp4") == true)
    }

    @Test
    fun `movie meta and streams resolve for built-in titles and return empty streams for unknown titles`() {
        val meta = MetaDetailsParser.parse(
            BuiltInOpenCinemaAddon.resolve("${BuiltInOpenCinemaAddon.SCHEME_PREFIX}/meta/movie/tt1254207.json"),
        )
        assertEquals("Big Buck Bunny", meta.name)
        assertEquals("2008", meta.releaseInfo)

        val streams = StreamParser.parse(
            payload = BuiltInOpenCinemaAddon.resolve("${BuiltInOpenCinemaAddon.SCHEME_PREFIX}/stream/movie/tt1254207.json"),
            addonName = "Open Cinema",
            addonId = "com.nuvio.opencinema",
        )
        assertEquals(1, streams.size)
        assertTrue(streams.first().url?.endsWith(".mp4") == true)

        val unknownStreams = StreamParser.parse(
            payload = BuiltInOpenCinemaAddon.resolve("${BuiltInOpenCinemaAddon.SCHEME_PREFIX}/stream/movie/tt9999999.json"),
            addonName = "Open Cinema",
            addonId = "com.nuvio.opencinema",
        )
        assertTrue(unknownStreams.isEmpty())
    }

    @Test
    fun `default addons list starts with Cinemeta and includes Open Cinema`() {
        assertEquals(DefaultAddons.CINEMETA_MANIFEST_URL, DefaultAddons.manifestUrls.first())
        assertTrue(BuiltInOpenCinemaAddon.MANIFEST_URL in DefaultAddons.manifestUrls)
        assertTrue(DefaultAddons.OPENSUBTITLES_V3_MANIFEST_URL in DefaultAddons.manifestUrls)
        assertFalse(BuiltInOpenCinemaAddon.handles("https://v3-cinemeta.strem.io/manifest.json"))
    }
}
