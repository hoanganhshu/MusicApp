package com.example.musicapp.ui

import android.util.Log
import com.example.musicapp.models.DataPlaylist
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class PlaylistModel {
    val supabase = createSupabaseClient(
        supabaseUrl = "https://burerdeouvzwqynmsolb.supabase.co",
        supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6ImJ1cmVyZGVvdXZ6d3F5bm1zb2xiIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NTU1MTY5MDgsImV4cCI6MjA3MTA5MjkwOH0.jlLACizTb9do1vxP-Lfbp8XpvPycKG2KsJIvDlF4OX8"
    ) {
        install(Auth)
        install(Postgrest)
        //install other modules
    }

    suspend fun getUserPlaylists(userId: String): List<DataPlaylist> = withContext(Dispatchers.IO) {
        try {
            supabase.from("playlists")
                .select {
                    filter { eq("user_id", userId) }
                    order(column = "created_at", order = Order.DESCENDING)
                }
                .decodeList<DataPlaylist>()
        } catch (e: Exception) {
            Log.e("Repo", "Lỗi lấy playlists: ${e.message}")
            emptyList()
        }
    }

    suspend fun getPlaylistsFromSupabase(): List<DataPlaylist> {

        return try {
            supabase
                .from("playlists")
                .select()
                .decodeList<DataPlaylist>()
        } catch (e: Exception) {
            Log.e("PlaylistPresenter", "Lỗi Supabase: ${e.message}")
            emptyList()
        }
    }

}