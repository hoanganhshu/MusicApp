package com.example.musicapp.ui

import android.content.Context
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch

class HomePresenter(private val view : HomeContract,private val model:HomeModel) {
    fun loadSong(){
        GlobalScope.launch(Dispatchers.Main) {
            val songs =model.getSong()
            view.showSong(songs)
        }
    }
    fun loadPopularSong(){
        GlobalScope.launch(Dispatchers.Main){
            val popularSongs=model.getPopularSong()
            view.showPopularSong(popularSongs)
        }
    }
    fun loadPopularAlbum(){
        GlobalScope.launch(Dispatchers.Main){
            val popularAlbums=model.getPopularAlbum()
            view.showPopularAlbums(popularAlbums)
        }
    }
    fun loadPopularRadio(){
        GlobalScope.launch(Dispatchers.Main){
            val popularRadio=model.getPopularRadio()
            view.showPopularRadio(popularRadio)
        }
    }
    fun loadPopularArtist(){
        GlobalScope.launch(Dispatchers.Main){
            val popularArtist=model.getPopularArtist()
            view.showPopularArtist(popularArtist)
        }
    }
    fun addSongToPlaylist(context: Context, playlistId: String, songId: Int) {
        (view as? Fragment)?.lifecycleScope?.launch {
            try {
                model.addSongToPlaylist(context, playlistId, songId)
                view.showMessage("Đã thêm bài hát vào playlist")
            } catch (e: Exception) {
                view.showError("Lỗi thêm bài hát: ${e.message}")
            }
        }
    }



}