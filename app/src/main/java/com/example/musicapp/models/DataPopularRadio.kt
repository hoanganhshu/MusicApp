package com.example.musicapp.models

import kotlinx.serialization.Serializable

@Suppress("PLUGIN_IS_NOT_ENABLED")
@Serializable
data class DataPopularRadio(
    val id: Int?,
    val name: String?,
    val streaming_url: String?,
    val genre: String?,
    val logo_url: String?,
    val discription: String?,
    val created_at : String?,
    val artist_id : Int?

)
