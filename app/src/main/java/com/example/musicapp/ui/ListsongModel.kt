package com.example.musicapp.ui

import android.util.Log
import com.example.musicapp.models.DataSong
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.from
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ListsongModel {
    val supabase = createSupabaseClient(
        supabaseUrl = "https://burerdeouvzwqynmsolb.supabase.co",
        supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6ImJ1cmVyZGVvdXZ6d3F5bm1zb2xiIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NTU1MTY5MDgsImV4cCI6MjA3MTA5MjkwOH0.jlLACizTb9do1vxP-Lfbp8XpvPycKG2KsJIvDlF4OX8"
    ) {
        install(Auth)
        install(Postgrest)
        //install other modules
    }
    suspend fun getSongsByAlbum(albumId: Int): List<DataSong> {
        return withContext(Dispatchers.IO) {
            try {
                val response = supabase
                    .from("songs")
                    .select { filter { eq("album_id", albumId) } }

                    .decodeList<DataSong>()

                response
            } catch (e: Exception) {
                Log.e("HomeModel", "Lỗi khi truy vấn album: ${e.message}")
                emptyList()
            }
        }
    }
    suspend fun getSongsByArtist(artistId: Int): List<DataSong> {
        return withContext(Dispatchers.IO) {
            try {
                val response = supabase
                    .from("songs")
                    .select { filter { eq("artist_id", artistId) } }

                    .decodeList<DataSong>()

                response
            } catch (e: Exception) {
                Log.e("HomeModel", "Lỗi khi truy vấn album: ${e.message}")
                emptyList()
            }
        }}
        suspend fun getRadioByArtist(artistId: Int): List<DataSong> {
            return withContext(Dispatchers.IO) {
                try {
                    val response = supabase
                        .from("radios")
                        .select { filter { eq("artist_id", artistId) } }

                        .decodeList<DataSong>()

                    response
                } catch (e: Exception) {
                    Log.e("HomeModel", "Lỗi khi truy vấn album: ${e.message}")
                    emptyList()
                }
            }
    }



}