package com.example.musicapp.ui

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class ListsongPresenter(private val view : ListsongContract,private val model : ListsongModel) {
    fun loadListsong(idplaylist: Int?,type : String?) {
        CoroutineScope(Dispatchers.Main).launch {

            val songs = idplaylist?.let { model.getSongsByAlbum(it) }
            view.showSongs(songs)

        }

    }
    fun loadListpopularalbum(idplaylist: Int?,type : String?) {
        CoroutineScope(Dispatchers.Main).launch {

                val songs = idplaylist?.let { model.getSongsByAlbum(it) }
                view.showSongsByAlbum(songs)

            }

    }
    fun loadListpopularradio(idplaylist: Int?,type : String?) {
        CoroutineScope(Dispatchers.Main).launch {

                val songs = idplaylist?.let { model.getRadioByArtist(it) }
                view.showSongsByRadio(songs)

            }

    }
    fun loadListpopularartist(idplaylist: Int?,type : String?) {
        CoroutineScope(Dispatchers.Main).launch {

                val songs = idplaylist?.let { model.getSongsByArtist(it) }
                view.showSongsByArtist(songs)

            }

    }


}