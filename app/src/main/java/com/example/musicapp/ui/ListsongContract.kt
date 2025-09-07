package com.example.musicapp.ui

import com.example.musicapp.models.DataSong

interface ListsongContract {
    fun showSongs(songs: List<DataSong>?)
    fun showSongsByAlbum(songs: List<DataSong>?)
    fun showSongsByRadio(songs: List<DataSong>?)
    fun showSongsByArtist(songs: List<DataSong>?)
}