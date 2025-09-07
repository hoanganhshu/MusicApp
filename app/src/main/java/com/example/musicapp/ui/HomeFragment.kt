package com.example.musicapp.ui

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.musicapp.R
import com.example.musicapp.models.DataPlaylist
import com.example.musicapp.models.DataPopularAlbum
import com.example.musicapp.models.DataPopularArtist
import com.example.musicapp.models.DataPopularRadio
import com.example.musicapp.models.DataPopularSong
import com.example.musicapp.models.DataSong
import com.example.musicapp.models.UserModel
import com.example.musicapp.ui.home.HomeActivity
import com.google.android.material.bottomsheet.BottomSheetDialog
import kotlinx.coroutines.launch

/**
 * A simple [Fragment] subclass.
 * Use the [HomeFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class HomeFragment : Fragment(), HomeContract {
    // TODO: Rename and change types of parameters
    private  val ARG_PARAM1 = "param1"
    private  val ARG_PARAM2 = "param2"
    private var param1: String? = null
    private var param2: String? = null
    private lateinit var recyclerView : RecyclerView
    private lateinit var  recyclerViewSongPopular : RecyclerView
    private lateinit var recyclerViewPopularAlbum : RecyclerView
    private lateinit var recyclerViewPopularArtist : RecyclerView
    private lateinit var recyclerViewPopularRadio   : RecyclerView

    private lateinit var songAdapter: Adaptersongyoulistentolately
    private lateinit var songPopularAdapter: AdapterPopularSong
    private lateinit var recyclerViewPopularAlbumAdapter : AdapterPopularAlbums
    private lateinit var recyclerViewPopularArtistAdapter : AdapterPopularArtist
    private lateinit var recyclerViewPopularRadioAdapter   : AdapterPopularRadio



    private lateinit var songs: List<DataSong>
    private lateinit var songspopular: List<DataPopularSong>
    private lateinit var popularAlbums: List<DataPopularAlbum>
    private lateinit var popularArtist: List<DataPopularArtist>
    private lateinit var popularRadio: List<DataPopularRadio>


    private lateinit var songPresenter: HomePresenter











    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val view = inflater.inflate(R.layout.fragment_home, container, false)

        // Khởi tạo RecyclerView
        recyclerViewSongPopular = view.findViewById(R.id.recyclerviewpopularasong)
        recyclerViewSongPopular.layoutManager =
            LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)

        recyclerView = view.findViewById(R.id.recyclerviewSongsyoulistentolately)
        recyclerView.layoutManager = LinearLayoutManager(requireContext()) // Chỉ gọi một lần

        recyclerViewPopularAlbum = view.findViewById(R.id.recyclerviewpopularalbums)
        recyclerViewPopularAlbum.layoutManager =
            LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)

        recyclerViewPopularArtist = view.findViewById(R.id.recyclerviewpopularartist)
        recyclerViewPopularArtist.layoutManager =
            LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)

        recyclerViewPopularRadio = view.findViewById(R.id.recyclerviewpopularradio)
        recyclerViewPopularRadio.layoutManager =
            LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)

        // Khởi tạo presenter và model
        songPresenter = HomePresenter(this, HomeModel())

        // Tải danh sách bài hát
        songPresenter.loadSong()
        songPresenter.loadPopularSong()
        songPresenter.loadPopularAlbum()
        songPresenter.loadPopularArtist()
        songPresenter.loadPopularRadio()








        return view
    }


    override fun showSong(songs: List<DataSong>) {
        this.songs = songs
        context?.let {
            songAdapter = Adaptersongyoulistentolately(
                songs,
                it,
                onItemClick = { selectedSong ->
                    // Click vào item -> phát nhạc
                    (activity as? HomeActivity)?.let { homeActivity ->
                        homeActivity.showMiniPlayer(selectedSong)
                        homeActivity.playSong(selectedSong)
                    }
                },
                onAddClick = { selectedSong ->

                    selectedSong.id?.let { it1 -> showAddToPlaylistBottomSheet(it1) }
                }
            )
            recyclerView.adapter = songAdapter
        }
    }
    private fun showAddToPlaylistBottomSheet(songId: Int) {
        val bottomSheet = BottomSheetDialog(requireContext())
        val view = layoutInflater.inflate(R.layout.bottom_sheet_select_playlist, null)
        bottomSheet.setContentView(view)

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerViewaddPlaylists)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())


        val adapter = PlaylistAdapter(emptyList(), requireContext()) { playlist ->
            songPresenter.addSongToPlaylist(requireContext(), playlist.id, songId)
            bottomSheet.dismiss()
        }
        recyclerView.adapter = adapter

        lifecycleScope.launch {
            val currentUser = UserModel.get(requireContext())
            if (currentUser != null) {
                val playlists = PlaylistModel().getUserPlaylists(currentUser.id)


                android.util.Log.d("BottomSheet", "Playlists count = ${playlists.size}")

                adapter.updatePlaylist(playlists)
            }
        }

        bottomSheet.show()
    }





    override fun showPopularSong(songspopular: List<DataPopularSong>) {
        this.songspopular = songspopular
        context?.let {
            songPopularAdapter = AdapterPopularSong(songspopular, it,{ selectedSong ->

                val intent = Intent(requireContext(), ListSong::class.java)
                val type = " popular_songs"

                intent.putExtra("id", selectedSong.album_id)
                intent.putExtra("name", selectedSong.name_song)
                intent.putExtra("image",selectedSong.image_url)
                intent.putExtra("type",type)
                this.startActivity(intent)
            })
            recyclerViewSongPopular.adapter = songPopularAdapter
        }
    }

    override fun showPopularAlbums(popularAlbums: List<DataPopularAlbum>) {
        this.popularAlbums = popularAlbums
        context?.let {
            recyclerViewPopularAlbumAdapter = AdapterPopularAlbums(popularAlbums, it,{ selectedAlbum ->

                val intent = Intent(requireContext(), ListSong::class.java)
                val type = " popular_albums"

                intent.putExtra("id", selectedAlbum.id)
                intent.putExtra("name", selectedAlbum.name)
                intent.putExtra("image",selectedAlbum.image_url)
                intent.putExtra("type",type)

                this.startActivity(intent)
            })
            recyclerViewPopularAlbum.adapter = recyclerViewPopularAlbumAdapter 
        }}

    override fun showPopularArtist(popularArtist: List<DataPopularArtist>) {
        this.popularArtist = popularArtist
        context?.let {
            recyclerViewPopularArtistAdapter = AdapterPopularArtist(popularArtist, it,{ selectedArtist ->

                val intent = Intent(requireContext(), ListSong::class.java)
                val type = " popular_artists"

                intent.putExtra("id", selectedArtist.id)
                intent.putExtra("name", selectedArtist.name)
                intent.putExtra("image",selectedArtist.image_url)
                intent.putExtra("type",type)
                this.startActivity(intent)
            })
            recyclerViewPopularArtist.adapter = recyclerViewPopularArtistAdapter // Gán adapter sau khi có dữ liệu
        }
    }





    override fun showPopularRadio(popularRadio: List<DataPopularRadio>) {
        this.popularRadio = popularRadio
        context?.let {
            recyclerViewPopularRadioAdapter = AdapterPopularRadio(popularRadio, it,{ selectedRadio ->

                val intent = Intent(requireContext(), ListSong::class.java)
                val type = " popular_raidos"

                intent.putExtra("id", selectedRadio.id)
                intent.putExtra("name", selectedRadio.name)
                intent.putExtra("image",selectedRadio.logo_url)
                intent.putExtra("type",type)
                this.startActivity(intent)
            })
            recyclerViewPopularRadio.adapter = recyclerViewPopularRadioAdapter // Gán adapter sau khi có dữ liệu
        }
    }

    override fun showUserPlaylists(playlists: List<DataPlaylist>) {

    }

    override fun showMessage(message: String) {

    }

    override fun showError(message: String) {

    }


    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment HomeFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            HomeFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}