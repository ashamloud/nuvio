package com.nuvio.app.features.collection

/**
 * Starter collection seeded once per profile on first launch so the Collections
 * view and Home screen have curated folders immediately available. Users can
 * edit, hide, or delete it at any time from Settings.
 */
internal object DefaultCollections {
    const val STARTER_COLLECTION_ID = "nuvio_default_collection"

    val collections: List<Collection> = listOf(
        Collection(
            id = STARTER_COLLECTION_ID,
            title = "Découverte & Classiques",
            pinToTop = false,
            viewMode = FolderViewMode.TABBED_GRID.name,
            showAllTab = true,
            folders = listOf(
                CollectionFolder(
                    id = "default_folder_popular_movies",
                    title = "Films populaires",
                    tileShape = "poster",
                    sources = listOf(
                        CollectionSource(
                            provider = "addon",
                            addonId = "com.linvo.cinemeta",
                            type = "movie",
                            catalogId = "top",
                        ),
                    ),
                ),
                CollectionFolder(
                    id = "default_folder_popular_series",
                    title = "Séries populaires",
                    tileShape = "poster",
                    sources = listOf(
                        CollectionSource(
                            provider = "addon",
                            addonId = "com.linvo.cinemeta",
                            type = "series",
                            catalogId = "top",
                        ),
                    ),
                ),
                CollectionFolder(
                    id = "default_folder_open_cinema",
                    title = "Cinéma Libre",
                    tileShape = "poster",
                    sources = listOf(
                        CollectionSource(
                            provider = "addon",
                            addonId = "com.nuvio.opencinema",
                            type = "movie",
                            catalogId = "open_cinema",
                        ),
                    ),
                ),
                CollectionFolder(
                    id = "default_folder_public_domain",
                    title = "Classiques Domaine Public",
                    tileShape = "poster",
                    sources = listOf(
                        CollectionSource(
                            provider = "addon",
                            addonId = "com.nuvio.opencinema",
                            type = "movie",
                            catalogId = "open_cinema_classics",
                        ),
                        CollectionSource(
                            provider = "addon",
                            addonId = "com.nuvio.opencinema",
                            type = "series",
                            catalogId = "open_cinema_series",
                        ),
                    ),
                ),
            ),
        ),
    )
}

