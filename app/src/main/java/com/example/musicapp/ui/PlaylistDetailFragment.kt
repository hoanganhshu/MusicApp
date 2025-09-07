package com.example.musicapp.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.musicapp.R
import com.example.musicapp.models.DataPlaylistSong
import com.example.musicapp.models.DataSong
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.postgrest
import kotlinx.coroutines.launch

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [PlaylistDetailFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class PlaylistDetailFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null
    private lateinit var playlistId: String
    private lateinit var adapter: Adaptersongyoulistentolately

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
        playlistId = arguments?.getString(ARG_PLAYLIST_ID) ?: ""
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_playlist_detail, container, false)

        val recyclerView = view.findViewById<RecyclerView>(R.id.reyclerviewdetailplaylist)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        adapter = Adaptersongyoulistentolately(
            emptyList(),
            requireContext(),
            onItemClick = { song ->

                Toast.makeText(requireContext(), "Click vào: ${song.name_song}", Toast.LENGTH_SHORT).show()
            },
            onAddClick = { song ->

                Toast.makeText(requireContext(), "Thêm vào playlist: ${song.name_song}", Toast.LENGTH_SHORT).show()
            }
        )

        recyclerView.adapter = adapter

        loadSongs()






        return view
    }
    private fun loadSongs() {
        val supabase = createSupabaseClient(
            supabaseUrl = "https://burerdeouvzwqynmsolb.supabase.co",
            supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6ImJ1cmVyZGVvdXZ6d3F5bm1zb2xiIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NTU1MTY5MDgsImV4cCI6MjA3MTA5MjkwOH0.jlLACizTb9do1vxP-Lfbp8XpvPycKG2KsJIvDlF4OX8"
        )  { install(Postgrest) }

        lifecycleScope.launch {
            try {
                // Lấy danh sách song_id trong playlist_songs theo playlistId
                val playlistSongs = supabase.postgrest.from("playlist_songs")
                    .select {
                        filter { eq("playlist_id", playlistId) }
                    }
                    .decodeList<DataPlaylistSong>()  // cần model cho playlist_songs

                val songIds = playlistSongs.map { it.song_id}

                if (songIds.isNotEmpty()) {

                    val songs = supabase.postgrest.from("songs")
                        .select() {
                            filter {
                                isIn("id", songIds) }
                        }
                        .decodeList<DataSong>()

                    adapter.updateSongs(songs)
                }
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(requireContext(), "Không tải được bài hát", Toast.LENGTH_SHORT).show()
            }
        }
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment PlaylistDetailFragment.
         */
        // TODO: Rename and change types and number of parameters

        public const val ARG_PLAYLIST_ID = "playlist_id"

        fun newInstance(playlistId: String): PlaylistDetailFragment {
            val fragment = PlaylistDetailFragment()
            val args = Bundle()
            args.putString(ARG_PLAYLIST_ID, playlistId)
            fragment.arguments = args
            return fragment
        }
}}