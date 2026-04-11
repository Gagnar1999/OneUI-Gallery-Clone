package apw.sec.android.gallery.apw.sec.android.gallery.repository

import apw.sec.android.gallery.AlbumItem

object AlbumRepository {
    var albumItems: List<AlbumItem> = emptyList()
    // groupName -> list of album folder names
    val groups: MutableMap<String, List<String>> = mutableMapOf()
}