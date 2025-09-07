package com.example.musicapp.ui

import com.example.musicapp.models.SearchType
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
class SearchPresenter(
    private val view: SearchContract,
    private val model: SearchModel
) {
    fun onSearchQueryChanged(query: String, type: SearchType) {
        if (query.isEmpty()) {
            view.clearSearchResults()
            return
        }


        kotlinx.coroutines.GlobalScope.launch(Dispatchers.IO) {
            when (type) {
                SearchType.SONG -> {
                    val result = model.search(query)
                    launch(Dispatchers.Main) { view.showSearchResults(result) }
                }
                SearchType.ALBUM -> {
                    val result = model.searchAlbums(query)
                    launch(Dispatchers.Main) { view.showSearchResultsForAlbum(result) }
                }
                SearchType.ARTIST -> {
                    val result = model.searchArtists(query)
                    launch(Dispatchers.Main) { view.showSearchResultsForArtist(result) }
                }
                SearchType.RADIO -> {
                    val result = model.searchRadios(query)
                    launch(Dispatchers.Main) { view.showSearchResultsForRadio(result) }
                }

                else -> {

                }
            }
        }
    }
}








