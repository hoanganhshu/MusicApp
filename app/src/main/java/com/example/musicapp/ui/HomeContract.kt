package com.example.musicapp.ui

import com.example.musicapp.models.DataPlaylist
import com.example.musicapp.models.DataPopularAlbum
import com.example.musicapp.models.DataPopularArtist
import com.example.musicapp.models.DataPopularRadio
import com.example.musicapp.models.DataPopularSong
import com.example.musicapp.models.DataSong

interface HomeContract {

        fun showSong(songs : List<DataSong>)
        fun showPopularSong(songs: List<DataPopularSong>)
        fun showPopularAlbums(popularAlbums: List<DataPopularAlbum>)
        fun showPopularArtist(popularArtist: List<DataPopularArtist>)
        fun showPopularRadio(popularradio: List<DataPopularRadio>)
        fun showUserPlaylists(playlists: List<DataPlaylist>)
        fun showMessage(message: String)
        fun showError(message: String)



}