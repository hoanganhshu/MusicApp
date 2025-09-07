package com.example.musicapp.models

import kotlinx.serialization.Serializable

@Serializable
data class DataPlaylistSong(
    val id: String? = null,
    val playlist_id: String,
    val song_id: Int,
    val created_at: String? = null
)
