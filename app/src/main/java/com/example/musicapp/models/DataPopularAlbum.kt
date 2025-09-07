package com.example.musicapp.models

import kotlinx.serialization.Serializable

@Suppress("PLUGIN_IS_NOT_ENABLED")
@Serializable
data class DataPopularAlbum(
    val id: Int?,
    val artist_id: Int?,
    val create_at: String?,  // Chuyển Timestamp thành String
    val discription: String?,
    val image_url: String?,
    val name : String?,
    val release_date : String?

)
