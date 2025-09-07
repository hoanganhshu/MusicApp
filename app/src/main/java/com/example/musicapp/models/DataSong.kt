package com.example.musicapp.models

import kotlinx.serialization.Serializable

@Suppress("PLUGIN_IS_NOT_ENABLED")
@Serializable
data class DataSong(
    val id: Int?,
    val name_song: String?,
    val duration: Int?,
    val album_id: Int?,
    val artist_id: Int?,
    val genre: String?,
    val file_url: String?,
    val lyrics: String?,
    val created_at: String?,  // Chuyển Timestamp thành String
    val image_url: String?,
    val discription : String?,
    val popular : Boolean?
)