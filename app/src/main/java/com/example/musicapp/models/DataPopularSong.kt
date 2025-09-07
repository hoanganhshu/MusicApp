package com.example.musicapp.models

import kotlinx.serialization.Serializable

@Suppress("PLUGIN_IS_NOT_ENABLED")
@Serializable


data class DataPopularSong(
    val id: Int?,
    val album_id: Int?,
    val artist_id: Int?,
    val created_at: String?,
    val image_url: String?,
    val name_song: String?
)