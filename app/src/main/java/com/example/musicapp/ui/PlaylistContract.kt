package com.example.musicapp.ui

import com.example.musicapp.models.DataPlaylist

interface PlaylistContract {

        fun showPlaylists(playlists: List<DataPlaylist>)
        fun showError(message: String)


        fun sortPlaylists(playlists: List<DataPlaylist>, sortType: PlayListSortType): List<DataPlaylist>

}