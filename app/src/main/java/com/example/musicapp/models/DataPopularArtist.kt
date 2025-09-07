package com.example.musicapp.models

import kotlinx.serialization.Serializable

@Suppress("PLUGIN_IS_NOT_ENABLED")
@Serializable
data class DataPopularArtist(
    val id: Int?,
    val name : String?,
    val bio : String?,
    val image_url : String?,
    val discription : String?,
    val created_at : String?
)
