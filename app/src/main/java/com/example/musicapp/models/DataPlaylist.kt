package com.example.musicapp.models

import kotlinx.serialization.Serializable


    @Serializable
    data class DataPlaylist(
        val id: String,
        val name: String,
        val description: String? = null,
        val image_url: String? = null,
        val user_id: String,
        val created_at: String
    )

