package com.example.musicapp.ui

import com.example.musicapp.models.DataPopularAlbum
import com.example.musicapp.models.DataPopularArtist
import com.example.musicapp.models.DataPopularRadio
import com.example.musicapp.models.DataSong
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.from
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class SearchModel {
    val supabase = createSupabaseClient(
        supabaseUrl = "https://burerdeouvzwqynmsolb.supabase.co",
        supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6ImJ1cmVyZGVvdXZ6d3F5bm1zb2xiIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NTU1MTY5MDgsImV4cCI6MjA3MTA5MjkwOH0.jlLACizTb9do1vxP-Lfbp8XpvPycKG2KsJIvDlF4OX8"
    ) {
        install(Auth)
        install(Postgrest)
        //install other modules
    }
    suspend fun search(query: String): List<DataSong> {
        return withContext(Dispatchers.IO) {
            val allSongs = supabase
                .from("songs")
                .select()
                .decodeList<DataSong>()

            allSongs.sortedBy { levenshteinDistance(it.name_song?.lowercase() ?: "", query.lowercase()) }

        }
    }
    suspend fun searchAlbums(query: String): List<DataPopularAlbum> {
        return withContext(Dispatchers.IO) {
            val allSongs = supabase
                .from("popular_albums")
                .select()
                .decodeList<DataPopularAlbum>()

            allSongs.sortedBy { levenshteinDistance(it.name?.lowercase() ?: "", query.lowercase()) }

        }
    }
    suspend fun searchArtists(query: String): List<DataPopularArtist> {
        return withContext(Dispatchers.IO) {
            val allSongs = supabase
                .from("popular_artists")
                .select()
                .decodeList<DataPopularArtist>()

            allSongs.sortedBy { levenshteinDistance(it.name?.lowercase() ?: "", query.lowercase()) }

        }
    }
    suspend fun searchRadios(query: String): List<DataPopularRadio> {
        return withContext(Dispatchers.IO) {
            val allSongs = supabase
                .from("popular_radios")
                .select()
                .decodeList<DataPopularRadio>()

            allSongs.sortedBy { levenshteinDistance(it.name?.lowercase() ?: "", query.lowercase()) }

        }
    }
    fun levenshteinDistance(lhs: String, rhs: String): Int {
        val lhsLength = lhs.length
        val rhsLength = rhs.length

        val dp = Array(lhsLength + 1) { IntArray(rhsLength + 1) }

        for (i in 0..lhsLength) dp[i][0] = i
        for (j in 0..rhsLength) dp[0][j] = j

        for (i in 1..lhsLength) {
            for (j in 1..rhsLength) {
                val cost = if (lhs[i - 1] == rhs[j - 1]) 0 else 1
                dp[i][j] = minOf(
                    dp[i - 1][j] + 1,
                    dp[i][j - 1] + 1,
                    dp[i - 1][j - 1] + cost
                )
            }
        }

        return dp[lhsLength][rhsLength]
    }

}