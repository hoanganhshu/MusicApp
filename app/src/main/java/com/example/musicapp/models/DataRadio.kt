package com.example.musicapp.models

import kotlinx.serialization.Serializable

@Suppress("PLUGIN_IS_NOT_ENABLED")
@Serializable
data class DataRadio(
    val id: Int?,
    val name: String?,
    val streaming_url: String?,
    val genre: String?,
    val logoUrl: String?,
    val discription: String?,
    val createdAt: String?,
    val popular : Boolean?,
    val artist_id : Int?// Chuyển Timestamp thành String
)
