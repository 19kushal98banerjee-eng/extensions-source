package eu.kanade.tachiyomi.extension.en.harimangavip

import eu.kanade.tachiyomi.extension.en.harimangavip.filters.FilterUtils
import eu.kanade.tachiyomi.multisrc.madara.Madara
import eu.kanade.tachiyomi.source.model.FilterList
import okhttp3.HttpUrl

class HarimangaVip : Madara(
    "Harimanga.vip",
    "https://www.harimanga.vip",
    "en",
) {

    override val versionId = 1

    override val useLoadMoreRequest = true

    override val mangaSubString = "manga"

    override val useNewChapterEndpoint = true

    override val fetchGenres = false

    override val id = 987654321012345678

    override fun getFilterList(): FilterList {
        return FilterUtils.getFilterList()
    }

    override fun searchPage(
        page: Int,
        query: String,
        filters: FilterList
    ): String {

        val url = HttpUrl.Builder()
            .scheme("https")
            .host("www.harimanga.vip")
            .addPathSegment("manga")
            .addQueryParameter("page", page.toString())
            .addQueryParameter("s", query)
            .addQueryParameter("post_type", "wp-manga")
            .build()

        return url.toString()
    }
}