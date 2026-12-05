package com.nuvio.app.features.addons

import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.add
import kotlinx.serialization.json.buildJsonArray
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

/**
 * Built-in Stremio-compatible catalog, metadata, and direct stream provider for
 * verified public-domain and Creative Commons films and series so the app has
 * playable movies, episodes, and metadata out of the box even offline.
 */
internal object BuiltInOpenCinemaAddon {
    const val SCHEME_PREFIX = "nuvio-builtin://open-cinema"
    const val MANIFEST_URL = "$SCHEME_PREFIX/manifest.json"
    private const val ADDON_ID = "com.nuvio.opencinema"
    private const val MOVIE_OPEN_CATALOG_ID = "open_cinema"
    private const val MOVIE_CLASSICS_CATALOG_ID = "open_cinema_classics"
    private const val SERIES_CATALOG_ID = "open_cinema_series"
    private const val SUPERMAN_SERIES_ID = "nuvio_open:superman_1941"

    private data class OpenCinemaMovie(
        val id: String,
        val catalogId: String,
        val name: String,
        val year: String,
        val runtime: String,
        val imdbRating: String,
        val genres: List<String>,
        val poster: String,
        val background: String,
        val description: String,
        val streamUrl: String,
        val streamTitle: String,
        val filename: String,
    )

    private data class OpenCinemaEpisode(
        val episode: Int,
        val title: String,
        val released: String,
        val streamUrl: String,
        val filename: String,
    )

    private val movies = listOf(
        OpenCinemaMovie(
            id = "tt1254207",
            catalogId = MOVIE_OPEN_CATALOG_ID,
            name = "Big Buck Bunny",
            year = "2008",
            runtime = "10 min",
            imdbRating = "6.8",
            genres = listOf("Animation", "Short", "Comedy"),
            poster = "https://images.metahub.space/poster/small/tt1254207/img",
            background = "https://images.metahub.space/background/medium/tt1254207/img",
            description = "'Big' Buck wakes up in his rabbit hole, only to be pestered by three critters, Gimera, Frank and Rinky. When Gimera kills a butterfly, Buck decides on a payback Predator-style.",
            streamUrl = "https://archive.org/download/BigBuckBunny_328/BigBuckBunny_512kb.mp4",
            streamTitle = "Archive.org · MP4 Direct\nCreative Commons · Blender Open Movie",
            filename = "BigBuckBunny_512kb.mp4",
        ),
        OpenCinemaMovie(
            id = "tt1727587",
            catalogId = MOVIE_OPEN_CATALOG_ID,
            name = "Sintel",
            year = "2010",
            runtime = "14 min",
            imdbRating = "7.6",
            genres = listOf("Animation", "Short", "Fantasy"),
            poster = "https://images.metahub.space/poster/small/tt1727587/img",
            background = "https://images.metahub.space/background/medium/tt1727587/img",
            description = "A lonely wanderer named Sintel searches for a baby dragon she once rescued and named Scales.",
            streamUrl = "https://archive.org/download/Sintel/sintel-2048-surround_512kb.mp4",
            streamTitle = "Archive.org · MP4 Direct\nCreative Commons · Blender Open Movie",
            filename = "sintel-2048-surround_512kb.mp4",
        ),
        OpenCinemaMovie(
            id = "tt2285752",
            catalogId = MOVIE_OPEN_CATALOG_ID,
            name = "Tears of Steel",
            year = "2012",
            runtime = "12 min",
            imdbRating = "5.6",
            genres = listOf("Short", "Sci-Fi"),
            poster = "https://images.metahub.space/poster/small/tt2285752/img",
            background = "https://images.metahub.space/background/medium/tt2285752/img",
            description = "In an apocalyptic future Amsterdam, a group of warriors and scientists attempts to stop destructive robots through a crucial memory from the past.",
            streamUrl = "https://archive.org/download/satplus-tears-of-steel/tears_of_steel_1080p.mp4",
            streamTitle = "Archive.org · 1080p MP4 Direct\nCreative Commons · Blender Open Movie",
            filename = "tears_of_steel_1080p.mp4",
        ),
        OpenCinemaMovie(
            id = "tt0807840",
            catalogId = MOVIE_OPEN_CATALOG_ID,
            name = "Elephants Dream",
            year = "2006",
            runtime = "11 min",
            imdbRating = "5.6",
            genres = listOf("Animation", "Short", "Sci-Fi"),
            poster = "https://images.metahub.space/poster/small/tt0807840/img",
            background = "https://images.metahub.space/background/medium/tt0807840/img",
            description = "Emo and Proog are two men exploring a strange industrial world of the future.",
            streamUrl = "https://archive.org/download/ElephantsDream/ed_1024_512kb.mp4",
            streamTitle = "Archive.org · MP4 Direct\nCreative Commons · Blender Open Movie",
            filename = "ed_1024_512kb.mp4",
        ),
        OpenCinemaMovie(
            id = "tt0032599",
            catalogId = MOVIE_CLASSICS_CATALOG_ID,
            name = "His Girl Friday",
            year = "1940",
            runtime = "92 min",
            imdbRating = "7.8",
            genres = listOf("Comedy", "Drama", "Romance"),
            poster = "https://images.metahub.space/poster/small/tt0032599/img",
            background = "https://images.metahub.space/background/medium/tt0032599/img",
            description = "When a newspaper editor's ace reporter ex-wife is about to quit her job and remarry, he buys himself time to win her back by promising her an exclusive interview with a death row convict.",
            streamUrl = "https://archive.org/download/his-girl-friday-1940_202507/His%20Girl%20Friday%20(1940).ia.mp4",
            streamTitle = "Archive.org · MP4 Direct\nPublic Domain Classic (1940)",
            filename = "His Girl Friday (1940).ia.mp4",
        ),
        OpenCinemaMovie(
            id = "tt0056923",
            catalogId = MOVIE_CLASSICS_CATALOG_ID,
            name = "Charade",
            year = "1963",
            runtime = "113 min",
            imdbRating = "7.8",
            genres = listOf("Comedy", "Mystery", "Romance"),
            poster = "https://images.metahub.space/poster/small/tt0056923/img",
            background = "https://images.metahub.space/background/medium/tt0056923/img",
            description = "Romance and intrigue ensue in Paris as a woman is pursued by several men who want to get their hands on a fortune her murdered husband had stolen.",
            streamUrl = "https://archive.org/download/charade_202604/Charade.ia.mp4",
            streamTitle = "Archive.org · MP4 Direct\nPublic Domain Classic (1963)",
            filename = "Charade.ia.mp4",
        ),
        OpenCinemaMovie(
            id = "tt0017925",
            catalogId = MOVIE_CLASSICS_CATALOG_ID,
            name = "The General",
            year = "1927",
            runtime = "79 min",
            imdbRating = "8.1",
            genres = listOf("Action", "Adventure", "Comedy"),
            poster = "https://images.metahub.space/poster/small/tt0017925/img",
            background = "https://images.metahub.space/background/medium/tt0017925/img",
            description = "An engineer must single-handedly recapture his beloved locomotive after it is seized by Union spies and return it through enemy lines.",
            streamUrl = "https://archive.org/download/the-general-1926_202506/The%20General%20(1926).mp4",
            streamTitle = "Archive.org · MP4 Direct\nPublic Domain Classic (1927)",
            filename = "The General (1926).mp4",
        ),
        OpenCinemaMovie(
            id = "tt0015324",
            catalogId = MOVIE_CLASSICS_CATALOG_ID,
            name = "Sherlock Jr.",
            year = "1924",
            runtime = "45 min",
            imdbRating = "8.1",
            genres = listOf("Action", "Comedy", "Romance"),
            poster = "https://images.metahub.space/poster/small/tt0015324/img",
            background = "https://images.metahub.space/background/medium/tt0015324/img",
            description = "A film projectionist longs to be a detective, and puts his meagre skills to work when he is framed by a rival for stealing his girlfriend's father's pocketwatch.",
            streamUrl = "https://archive.org/download/sherlock.-jr..-1924.1080p.-blu-ray.x-264-yts.-am/Sherlock.Jr..1924.1080p.BluRay.x264-%5BYTS.AM%5D.mp4",
            streamTitle = "Archive.org · 1080p MP4 Direct\nPublic Domain Classic (1924)",
            filename = "Sherlock.Jr..1924.1080p.BluRay.x264-[YTS.AM].mp4",
        ),
        OpenCinemaMovie(
            id = "tt0019421",
            catalogId = MOVIE_CLASSICS_CATALOG_ID,
            name = "Steamboat Bill, Jr.",
            year = "1928",
            runtime = "70 min",
            imdbRating = "7.8",
            genres = listOf("Action", "Comedy", "Drama"),
            poster = "https://images.metahub.space/poster/small/tt0019421/img",
            background = "https://images.metahub.space/background/medium/tt0019421/img",
            description = "The effete son of a cantankerous riverboat captain comes to join his father's crew.",
            streamUrl = "https://archive.org/download/SteamboatBillJr/Steamboat_Bill.Jr_512kb.mp4",
            streamTitle = "Archive.org · MP4 Direct\nPublic Domain Classic (1928)",
            filename = "Steamboat_Bill.Jr_512kb.mp4",
        ),
        OpenCinemaMovie(
            id = "tt0013442",
            catalogId = MOVIE_CLASSICS_CATALOG_ID,
            name = "Nosferatu",
            year = "1922",
            runtime = "94 min",
            imdbRating = "7.8",
            genres = listOf("Fantasy", "Horror"),
            poster = "https://images.metahub.space/poster/small/tt0013442/img",
            background = "https://images.metahub.space/background/medium/tt0013442/img",
            description = "Vampire Count Orlok expresses interest in a new residence and real estate agent Hutter's wife.",
            streamUrl = "https://archive.org/download/nosferatu.-1922/Nosferatu.1922.ia.mp4",
            streamTitle = "Archive.org · MP4 Direct\nPublic Domain Classic (1922)",
            filename = "Nosferatu.1922.ia.mp4",
        ),
    )

    private val supermanEpisodes = listOf(
        1 to ("The Mad Scientist" to "1941-09-26" to "Superman E01 - The Mad Scientist (1941).mp4"),
        2 to ("The Mechanical Monsters" to "1941-11-28" to "Superman E02 - The Mechanical Monsters (1941).mp4"),
        3 to ("Billion Dollar Limited" to "1942-01-09" to "Superman E03 - Billion Dollar Limited (1942).mp4"),
        4 to ("The Arctic Giant" to "1942-02-27" to "Superman E04 - The Arctic Giant (1942).mp4"),
        5 to ("The Bulleteers" to "1942-03-27" to "Superman E05 - The Bulleteers (1942).mp4"),
        6 to ("The Magnetic Telescope" to "1942-04-24" to "Superman E06 - The Magnetic Telescope (1942).mp4"),
        7 to ("Electric Earthquake" to "1942-05-15" to "Superman E07 - Electric Earthquake (1942).mp4"),
        8 to ("Volcano" to "1942-07-10" to "Superman E08 - Volcano (1942).mp4"),
        9 to ("Terror on the Midway" to "1942-08-30" to "Superman E09 - Terror on the Midway (1942).mp4"),
        10 to ("Japoteurs" to "1942-09-18" to "Superman E10 - Japoteurs (1942).mp4"),
        11 to ("Showdown" to "1942-10-16" to "Superman E11 - Showdown (1942).mp4"),
        12 to ("Eleventh Hour" to "1942-11-20" to "Superman E12 - Eleventh Hour (1942).mp4"),
        13 to ("Destruction Inc." to "1942-12-25" to "Superman E13 - Destruction Inc. (1943).mp4"),
        14 to ("The Mummy Strikes" to "1943-02-19" to "Superman E14 - The Mummy Strikes (1943).mp4"),
        15 to ("Jungle Drums" to "1943-03-26" to "Superman E15 - Jungle Drums (1943).mp4"),
        16 to ("The Underground World" to "1943-06-18" to "Superman E16 - The Underground World (1943).mp4"),
        17 to ("Secret Agent" to "1943-07-30" to "Superman E17 - Secret Agent (1943).mp4"),
    ).map { (ep, data) ->
        val (titleAndDate, filename) = data
        val (title, released) = titleAndDate
        val encodedFile = filename.encodeAddonPathSegment()
        OpenCinemaEpisode(
            episode = ep,
            title = title,
            released = "${released}T00:00:00.000Z",
            streamUrl = "https://archive.org/download/superman-the-complete-collection-fleischerfamous-studios/$encodedFile",
            filename = filename,
        )
    }

    private const val SUPERMAN_POSTER =
        "https://archive.org/services/img/superman-the-complete-collection-fleischerfamous-studios"

    private val openGenres: List<String> = movies
        .filter { it.catalogId == MOVIE_OPEN_CATALOG_ID }
        .flatMap { it.genres }
        .distinct()

    private val classicsGenres: List<String> = movies
        .filter { it.catalogId == MOVIE_CLASSICS_CATALOG_ID }
        .flatMap { it.genres }
        .distinct()

    fun handles(url: String): Boolean =
        url.trim().startsWith(SCHEME_PREFIX, ignoreCase = true)

    fun resolve(url: String): String {
        val trimmed = url.trim()
        require(handles(trimmed)) { "Unsupported built-in add-on URL: $url" }
        val path = trimmed.substring(SCHEME_PREFIX.length).substringBefore("?")
        return when {
            path == "/manifest.json" || path.isEmpty() -> manifestJson()
            matchesCatalogPath(path, "movie", MOVIE_CLASSICS_CATALOG_ID) ->
                movieCatalogJson(MOVIE_CLASSICS_CATALOG_ID, path)
            matchesCatalogPath(path, "movie", MOVIE_OPEN_CATALOG_ID) ->
                movieCatalogJson(MOVIE_OPEN_CATALOG_ID, path)
            matchesCatalogPath(path, "series", SERIES_CATALOG_ID) ->
                seriesCatalogJson(path)
            path.startsWith("/meta/movie/") -> movieMetaJson(path)
            path.startsWith("/meta/series/") -> seriesMetaJson(path)
            path.startsWith("/stream/movie/") -> movieStreamJson(path)
            path.startsWith("/stream/series/") -> seriesStreamJson(path)
            else -> error("Unsupported built-in add-on route: $url")
        }
    }

    private fun matchesCatalogPath(path: String, type: String, catalogId: String): Boolean {
        val base = "/catalog/$type/$catalogId"
        return path == "$base.json" || path.startsWith("$base/")
    }

    private fun manifestJson(): String = buildJsonObject {
        put("id", ADDON_ID)
        put("name", "Open Cinema")
        put("version", "1.1.0")
        put("description", "Built-in catalogs, series episodes, and direct streams for verified public-domain and Creative Commons media.")
        put("resources", buildJsonArray {
            add("catalog")
            add("meta")
            add("stream")
        })
        put("types", buildJsonArray {
            add("movie")
            add("series")
        })
        put("idPrefixes", buildJsonArray {
            add("tt")
            add("nuvio_open:")
        })
        put("catalogs", buildJsonArray {
            add(movieCatalogDescriptor(MOVIE_OPEN_CATALOG_ID, "Open Cinema", openGenres))
            add(movieCatalogDescriptor(MOVIE_CLASSICS_CATALOG_ID, "Public Domain Classics", classicsGenres))
            add(buildJsonObject {
                put("type", "series")
                put("id", SERIES_CATALOG_ID)
                put("name", "Public Domain Series")
                put("extra", buildJsonArray {
                    add(buildJsonObject {
                        put("name", "genre")
                        put("options", buildJsonArray {
                            add("Animation")
                            add("Action")
                            add("Sci-Fi")
                        })
                    })
                    add(buildJsonObject { put("name", "search") })
                    add(buildJsonObject { put("name", "skip") })
                })
            })
        })
    }.toString()

    private fun movieCatalogDescriptor(id: String, name: String, genres: List<String>): JsonObject =
        buildJsonObject {
            put("type", "movie")
            put("id", id)
            put("name", name)
            put("extra", buildJsonArray {
                add(buildJsonObject {
                    put("name", "genre")
                    put("options", buildJsonArray {
                        genres.forEach(::add)
                    })
                })
                add(buildJsonObject { put("name", "search") })
                add(buildJsonObject { put("name", "skip") })
            })
        }

    private fun movieCatalogJson(catalogId: String, path: String): String {
        val extras = parseExtraParams(path.removePrefix("/catalog/movie/$catalogId"))
        val searchQuery = extras["search"]?.trim().orEmpty()
        val genreFilter = extras["genre"]?.trim().orEmpty()
        val skip = extras["skip"]?.toIntOrNull()?.coerceAtLeast(0) ?: 0

        val baseList = if (searchQuery.isNotEmpty()) {
            movies
        } else {
            movies.filter { it.catalogId == catalogId }
        }
        val filtered = baseList.filter { title ->
            val matchesGenre = genreFilter.isEmpty() ||
                title.genres.any { it.equals(genreFilter, ignoreCase = true) }
            val matchesSearch = searchQuery.isEmpty() ||
                title.name.contains(searchQuery, ignoreCase = true) ||
                title.description.contains(searchQuery, ignoreCase = true) ||
                title.genres.any { it.contains(searchQuery, ignoreCase = true) }
            matchesGenre && matchesSearch
        }.distinctBy(OpenCinemaMovie::id)

        val paged = if (skip >= filtered.size) emptyList() else filtered.drop(skip)
        return buildJsonObject {
            put("metas", buildJsonArray {
                paged.forEach { add(it.toMetaJson()) }
            })
        }.toString()
    }

    private fun seriesCatalogJson(path: String): String {
        val extras = parseExtraParams(path.removePrefix("/catalog/series/$SERIES_CATALOG_ID"))
        val searchQuery = extras["search"]?.trim().orEmpty()
        val genreFilter = extras["genre"]?.trim().orEmpty()
        val skip = extras["skip"]?.toIntOrNull()?.coerceAtLeast(0) ?: 0

        val seriesGenres = listOf("Animation", "Action", "Sci-Fi")
        val seriesTitle = "Superman (Fleischer Studios)"
        val seriesDesc = "The complete 1941–1943 Fleischer and Famous Studios animated Superman theatrical shorts, in the public domain."
        val matchesGenre = genreFilter.isEmpty() ||
            seriesGenres.any { it.equals(genreFilter, ignoreCase = true) }
        val matchesSearch = searchQuery.isEmpty() ||
            seriesTitle.contains(searchQuery, ignoreCase = true) ||
            seriesDesc.contains(searchQuery, ignoreCase = true) ||
            seriesGenres.any { it.contains(searchQuery, ignoreCase = true) }

        val items = if (skip == 0 && matchesGenre && matchesSearch) {
            listOf(supermanSeriesMetaJson(includeVideos = false))
        } else {
            emptyList()
        }
        return buildJsonObject {
            put("metas", buildJsonArray {
                items.forEach(::add)
            })
        }.toString()
    }

    private fun movieMetaJson(path: String): String {
        val id = extractResourceId(path, "/meta/movie/")
        val item = movies.firstOrNull { it.id.equals(id, ignoreCase = true) }
            ?: error("Title '$id' not found in Open Cinema")
        return buildJsonObject {
            put("meta", item.toMetaJson())
        }.toString()
    }

    private fun seriesMetaJson(path: String): String {
        val id = extractResourceId(path, "/meta/series/")
        if (!id.equals(SUPERMAN_SERIES_ID, ignoreCase = true)) {
            error("Series '$id' not found in Open Cinema")
        }
        return buildJsonObject {
            put("meta", supermanSeriesMetaJson(includeVideos = true))
        }.toString()
    }

    private fun movieStreamJson(path: String): String {
        val id = extractResourceId(path, "/stream/movie/")
        val item = movies.firstOrNull { it.id.equals(id, ignoreCase = true) }
        val streams: JsonArray = buildJsonArray {
            if (item != null) {
                add(buildJsonObject {
                    put("name", "Open Cinema")
                    put("title", item.streamTitle)
                    put("url", item.streamUrl)
                    put("behaviorHints", buildJsonObject {
                        put("filename", item.filename)
                    })
                })
            }
        }
        return buildJsonObject {
            put("streams", streams)
        }.toString()
    }

    private fun seriesStreamJson(path: String): String {
        val id = extractResourceId(path, "/stream/series/")
        val parts = id.split(":")
        val episodeNumber = if (id.startsWith("$SUPERMAN_SERIES_ID:", ignoreCase = true)) {
            parts.lastOrNull()?.toIntOrNull()
        } else {
            null
        }
        val ep = episodeNumber?.let { num ->
            supermanEpisodes.firstOrNull { it.episode == num }
        }
        val streams: JsonArray = buildJsonArray {
            if (ep != null) {
                add(buildJsonObject {
                    put("name", "Open Cinema")
                    put("title", "Archive.org · MP4 Direct\nFleischer Studios (1941–1943) · S01E${ep.episode.toString().padStart(2, '0')}")
                    put("url", ep.streamUrl)
                    put("behaviorHints", buildJsonObject {
                        put("filename", ep.filename)
                        put("bingeGroup", "nuvio-open-superman-1941")
                    })
                })
            }
        }
        return buildJsonObject {
            put("streams", streams)
        }.toString()
    }

    private fun OpenCinemaMovie.toMetaJson(): JsonObject = buildJsonObject {
        put("id", id)
        put("type", "movie")
        put("name", name)
        put("poster", poster)
        put("background", background)
        put("description", description)
        put("releaseInfo", year)
        put("runtime", runtime)
        put("imdbRating", imdbRating)
        put("genres", buildJsonArray {
            genres.forEach(::add)
        })
    }

    private fun supermanSeriesMetaJson(includeVideos: Boolean): JsonObject = buildJsonObject {
        put("id", SUPERMAN_SERIES_ID)
        put("type", "series")
        put("name", "Superman (Fleischer Studios)")
        put("poster", SUPERMAN_POSTER)
        put("background", SUPERMAN_POSTER)
        put("description", "The complete 1941–1943 Fleischer and Famous Studios animated Superman theatrical shorts, in the public domain.")
        put("releaseInfo", "1941-1943")
        put("runtime", "9 min")
        put("genres", buildJsonArray {
            add("Animation")
            add("Action")
            add("Sci-Fi")
        })
        if (includeVideos) {
            put("videos", buildJsonArray {
                supermanEpisodes.forEach { ep ->
                    add(buildJsonObject {
                        put("id", "$SUPERMAN_SERIES_ID:1:${ep.episode}")
                        put("title", ep.title)
                        put("season", 1)
                        put("episode", ep.episode)
                        put("released", ep.released)
                        put("thumbnail", SUPERMAN_POSTER)
                        put("overview", "Fleischer / Famous Studios animated short #${ep.episode}: ${ep.title}.")
                    })
                }
            })
        }
    }

    private fun extractResourceId(path: String, prefix: String): String =
        path.removePrefix(prefix)
            .removeSuffix(".json")
            .substringBefore("/")
            .decodePercent()

    private fun parseExtraParams(suffix: String): Map<String, String> {
        val raw = suffix.removePrefix("/").removeSuffix(".json")
        if (raw.isBlank()) return emptyMap()
        return raw.split("&").mapNotNull { pair ->
            val separator = pair.indexOf('=')
            if (separator <= 0) return@mapNotNull null
            val key = pair.substring(0, separator).decodePercent()
            val value = pair.substring(separator + 1).decodePercent()
            key to value
        }.toMap()
    }

    private fun String.decodePercent(): String {
        if (!contains('%')) return this
        val bytes = ArrayList<Byte>(length)
        var i = 0
        while (i < length) {
            val ch = this[i]
            if (ch == '%' && i + 2 < length) {
                val hex = substring(i + 1, i + 3).toIntOrNull(16)
                if (hex != null) {
                    bytes.add(hex.toByte())
                    i += 3
                    continue
                }
            }
            bytes.addAll(ch.toString().encodeToByteArray().toList())
            i++
        }
        return bytes.toByteArray().decodeToString()
    }
}
