package com.example.musicapp.ui

import com.example.musicapp.models.DataPlaylist
import com.example.musicapp.models.UserModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class PlaylistPresenter (
    private val view: PlaylistContract,
    private val model: PlaylistModel,


) : PlaylistContract {
    private lateinit var user : UserModel
    override fun sortPlaylists(playlists: List<DataPlaylist>, sortType: PlayListSortType): List<DataPlaylist> {
        return when (sortType) {
            PlayListSortType.RECENT -> playlists.sortedByDescending { it.created_at }
            PlayListSortType.NEWEST_ADDED -> playlists.sortedByDescending { it.created_at }
            PlayListSortType.ALPHABET -> playlists.sortedBy { it.name.lowercase() }
            PlayListSortType.CREATOR -> playlists.sortedBy { it.user_id } // nếu bạn có thêm tên người tạo thì sort theo tên
        }
    }

    override fun showPlaylists(playlists: List<DataPlaylist>) {


    }

    override fun showError(message: String) {

    }


     fun loadPlaylists() {
        CoroutineScope(Dispatchers.Main).launch {
            val userId = user.id
            if (userId == null) {
                view.showError("Người dùng chưa đăng nhập.")
                return@launch
            }

            val playlists = model.getUserPlaylists(userId)
            if (playlists.isEmpty()) {
                view.showError("Không có playlist nào.")
            } else {
                view.showPlaylists(playlists)
            }
        }
    }




}