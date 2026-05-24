package eu.kanade.tachiyomi.extension.en.harimangavip.filters

import eu.kanade.tachiyomi.source.model.Filter
import eu.kanade.tachiyomi.source.model.FilterList

object FilterUtils {

    class GenreFilter(genres: List<Pair<String, String>>) :
        Filter.Select<String>(
            "Genre",
            genres.map { it.first }.toTypedArray(),
        ) {
        val value = genres[state].second
    }

    class StatusFilter :
        Filter.Select<String>(
            "Status",
            arrayOf(
                "All",
                "Ongoing",
                "Completed",
            ),
        )

    class OrderByFilter :
        Filter.Select<String>(
            "Order By",
            arrayOf(
                "Latest",
                "Popular",
                "A-Z",
                "Rating",
            ),
        )

    val genres = listOf(
        "Action" to "action",
        "Adventure" to "adventure",
        "Comedy" to "comedy",
        "Drama" to "drama",
        "Fantasy" to "fantasy",
        "Romance" to "romance",
        "School Life" to "school-life",
        "Sci-fi" to "sci-fi",
        "Shounen" to "shounen",
        "Slice of Life" to "slice-of-life",
        "Supernatural" to "supernatural",
    )

    fun getFilterList() = FilterList(
        Filter.Header("Harimanga.vip Filters"),
        GenreFilter(genres),
        StatusFilter(),
        OrderByFilter(),
    )
}