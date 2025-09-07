package com.example.musicapp.ui

import DataFollow
import PlaylistSongInsert
import android.content.Context
import android.util.Log
import com.example.musicapp.models.DataPlaylist
import com.example.musicapp.models.DataPopularAlbum
import com.example.musicapp.models.DataPopularArtist
import com.example.musicapp.models.DataPopularRadio
import com.example.musicapp.models.DataPopularSong
import com.example.musicapp.models.DataSong
import com.example.musicapp.models.UserModel
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.postgrest
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class HomeModel {

    val supabase = createSupabaseClient(
        supabaseUrl = "https://burerdeouvzwqynmsolb.supabase.co",
        supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6ImJ1cmVyZGVvdXZ6d3F5bm1zb2xiIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NTU1MTY5MDgsImV4cCI6MjA3MTA5MjkwOH0.jlLACizTb9do1vxP-Lfbp8XpvPycKG2KsJIvDlF4OX8"
    ) {
        install(Auth)
        install(Postgrest)
        //install other modules
    }

    suspend fun getSong(): List<DataSong> {
        return withContext(Dispatchers.IO) {
            try {
                Log.d("HomeModel", "Fetching songs from Supabase...")

                val response = supabase.from("songs").select().decodeList<DataSong>()

                // In ra chi tiết các bài hát nhận được
                Log.d("HomeModel", "Received songs: ${response.size} items")
                response.forEach {
                    Log.d("HomeModel", "Song: ${it.name_song}, Artist ID: ${it.artist_id}, Album ID: ${it.album_id}, Image URL: ${it.image_url}")
                }

                response
            } catch (e: Exception) {
                Log.e("HomeModel", "Error fetching songs: ${e.message}")
                emptyList<DataSong>()
            }
        }
    }

    suspend fun getPopularSong(): List<DataPopularSong> {
        return withContext(Dispatchers.IO) {
            try {
                Log.d("HomeModel", "Fetching popular songs from Supabase...")

                val response = supabase.from("popular_songs").select().decodeList<DataPopularSong>()

                // In ra chi tiết các bài hát phổ biến nhận được
                Log.d("HomeModel", "Received popular songs: ${response.size} items")
                response.forEach {
                    Log.d("HomeModel", "Popular Song: ${it.name_song}, Image URL: ${it.image_url}")
                }

                response
            } catch (e: Exception) {
                Log.e("HomeModel", "Error fetching popular songs: ${e.message}")
                emptyList<DataPopularSong>()
            }
        }
    }

    suspend fun getPopularRadio(): List<DataPopularRadio> {
        return withContext(Dispatchers.IO) {
            try {
                Log.d("HomeModel", "Fetching popular radios from Supabase...")

                val response = supabase.from("popular_radios").select().decodeList<DataPopularRadio>()

                // In ra chi tiết các radio phổ biến nhận được
                Log.d("HomeModel", "Received popular radios: ${response.size} items")
                response.forEach {
                    Log.d("HomeModel", "Radio: ${it.name}, Image URL: ${it.logo_url}")
                }

                response
            } catch (e: Exception) {
                Log.e("HomeModel", "Error fetching popular radios: ${e.message}")
                emptyList<DataPopularRadio>()
            }
        }
    }

    suspend fun getPopularAlbum(): List<DataPopularAlbum> {
        return withContext(Dispatchers.IO) {
            try {
                Log.d("HomeModel", "Fetching popular albums from Supabase...")

                val response = supabase.from("popular_albums").select().decodeList<DataPopularAlbum>()

                // In ra chi tiết các album phổ biến nhận được
                Log.d("HomeModel", "Received popular albums: ${response.size} items")
                response.forEach {
                    Log.d("HomeModel", "Album: ${it.name}, Artist: ${it.id}, Image URL: ${it.image_url}")
                }

                response
            } catch (e: Exception) {
                Log.e("HomeModel", "Error fetching popular albums: ${e.message}")
                emptyList<DataPopularAlbum>()
            }
        }
    }

    suspend fun getPopularArtist(): List<DataPopularArtist> {
        return withContext(Dispatchers.IO) {
            try {
                Log.d("HomeModel", "Fetching popular artists from Supabase...")

                val response = supabase.from("popular_artists").select().decodeList<DataPopularArtist>()

                // In ra chi tiết các nghệ sĩ phổ biến nhận được
                Log.d("HomeModel", "Received popular artists: ${response.size} items")
                response.forEach {
                    Log.d("HomeModel", "Artist: ${it.name}, Image URL: ${it.image_url}")
                }

                response
            } catch (e: Exception) {
                Log.e("HomeModel", "Error fetching popular artists: ${e.message}")
                emptyList<DataPopularArtist>()
            }
        }
    }
    suspend fun follow(
        userId: String,
        targetId: Long,
        targetType: String
    ) {
        withContext(Dispatchers.IO) {
            try {
                val data = mapOf(
                    "user_id" to userId,
                    "target_id" to targetId,
                    "target_type" to targetType
                )

                val response = supabase
                    .from("follows")
                    .insert(data)

                Log.d("HomeModel", "Theo dõi thành công!")
            } catch (e: Exception) {
                Log.e("HomeModel", "Lỗi khi theo dõi: ${e.message}")
            }
        }
    }
    suspend fun hasFollowed(userId: String, targetId: Long, targetType: String): Boolean {
        return withContext(Dispatchers.IO) {
            try {
                val result = supabase
                    .from("follows")
                    .select() {
                        filter {
                        eq("user_id", userId)
                        eq("target_id", targetId)
                        eq("target_type", targetType)


                    }}.decodeList<DataFollow>()
                return@withContext result.isNotEmpty()
            } catch (e: Exception) {
                Log.e("HomeModel", "Lỗi kiểm tra follow: ${e.message}")
                return@withContext false
            }
        }
    }
    suspend fun unfollow(
        userId: String,
        targetId: Long,
        targetType: String
    ) {
        withContext(Dispatchers.IO) {
            try {
                val response = supabase
                    .from("follows")
                    .delete(){filter {
                    eq("user_id", userId)
                    eq("target_id", targetId)
                    eq("target_type", targetType)
                    }}


                    Log.d("HomeModel", "Hủy theo dõi thành công!")


            } catch (e: Exception) {
                Log.e("HomeModel", "Lỗi khi hủy theo dõi: ${e.message}")
            }
        }
    }
    suspend fun getUserPlaylists(context: Context): List<DataPlaylist> {
        val currentUser = UserModel.get(context) ?: return emptyList()


        return supabase.postgrest.from("playlists")
            .select {
                filter {
                    eq("user_id", currentUser.id)
                }
            }
            .decodeList<DataPlaylist>()
    }
    suspend fun addSongToPlaylist(context: Context, playlistId: String, songId: Int) {
        try {
            val data = PlaylistSongInsert(
                playlist_id = playlistId,
                song_id = songId
            )

            val result = supabase.postgrest.from("playlist_songs").insert(data)
            Log.d("AddSong", "Insert result = $result")
        } catch (e: Exception) {
            Log.e("AddSong", "Insert failed: ${e.message}", e)
        }
    }







}
