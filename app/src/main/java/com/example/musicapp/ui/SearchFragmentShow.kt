



import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.appcompat.widget.SearchView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.musicapp.R
import com.example.musicapp.models.DataPopularAlbum
import com.example.musicapp.models.DataPopularArtist
import com.example.musicapp.models.DataPopularRadio
import com.example.musicapp.models.DataSong
import com.example.musicapp.models.SearchType
import com.example.musicapp.ui.ListSong
import com.example.musicapp.ui.NowPlayingActivity
import com.example.musicapp.ui.SearchAdapter
import com.example.musicapp.ui.SearchContract
import com.example.musicapp.ui.SearchModel
import com.example.musicapp.ui.SearchPresenter

class SearchFragmentShow : Fragment(), SearchContract {

    private lateinit var presenter: SearchPresenter
    private lateinit var searchView: SearchView
    private lateinit var recyclerView: RecyclerView
    private lateinit var songAdapter: SearchAdapter


    private var currentType: SearchType = SearchType.SONG

    private lateinit var buttonSong: Button
    private lateinit var buttonRadio: Button
    private lateinit var buttonArtist: Button
    private lateinit var buttonAlbum: Button




    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val view = inflater.inflate(R.layout.fragment_search_show, container, false)
        buttonSong = view.findViewById(R.id.buttonsearchview)
        buttonRadio = view.findViewById(R.id.button2searchviewRadio)
        buttonArtist = view.findViewById(R.id.button3searchviewartist)
        buttonAlbum = view.findViewById(R.id.button4searchviewalbum)

        searchView = view.findViewById(R.id.searchViewfragmentshow)
        recyclerView = view.findViewById(R.id.recyclerViewSongSearch)

        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        songAdapter = SearchAdapter(emptyList(), requireContext()) { }


        recyclerView.adapter = songAdapter

        presenter = SearchPresenter(this, SearchModel())



        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                query?.let { presenter.onSearchQueryChanged(it,currentType) }
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                newText?.let { presenter.onSearchQueryChanged(it,currentType) }
                searchView.clearFocus()
                return true
            }
        })
        view.findViewById<Button>(R.id.buttonsearchview).setOnClickListener {
            currentType = SearchType.SONG
            searchView.setQuery("", false)
        }
        view.findViewById<Button>(R.id.button2searchviewRadio).setOnClickListener {
            currentType = SearchType.RADIO
            searchView.setQuery("", false)
        }
        view.findViewById<Button>(R.id.button3searchviewartist).setOnClickListener {
            currentType = SearchType.ARTIST
            searchView.setQuery("", false)
        }
        view.findViewById<Button>(R.id.button4searchviewalbum).setOnClickListener {
            currentType = SearchType.ALBUM
            searchView.setQuery("", false)
        }


        return view
    }

    override fun showSearchResults(songs: List<DataSong>) {
        val searchResults = songs.map { SearchResult.SongItem(it) }
        songAdapter = SearchAdapter(searchResults, requireContext()) { item ->
            when (item) {
                is SearchResult.SongItem -> {
                    val intent = Intent(requireContext(),NowPlayingActivity::class.java)
                    intent.putExtra("song_name", item.song.name_song)
                    intent.putExtra("song_image", item.song.image_url)
                    intent.putExtra("lyrics", item.song.lyrics)
                    intent.putExtra("name", item.song.name_song)
                    intent.putExtra("discription", item.song.discription)

                    startActivity(intent)
                }
                else -> {}
            }
        }
        recyclerView.adapter = songAdapter
    }

    override fun clearSearchResults() {
        songAdapter = SearchAdapter(emptyList(), requireContext()) { }
        recyclerView.adapter = songAdapter
    }

    override fun showSearchResultsForAlbum(albums: List<DataPopularAlbum>) {
        val searchResults = albums.map { SearchResult.AlbumItem(it) }
        songAdapter = SearchAdapter(searchResults, requireContext()) { item ->
            if (item is SearchResult.AlbumItem) {
                val intent = Intent(requireContext(), ListSong::class.java)
                intent.putExtra("id", item.album.id)
                intent.putExtra("name", item.album.name)
                intent.putExtra("image", item.album.image_url)
                intent.putExtra("type", "popular_albums")
                startActivity(intent)
            }
        }
        recyclerView.adapter = songAdapter
    }

    override fun showSearchResultsForArtist(artists: List<DataPopularArtist>) {
        val searchResults = artists.map { SearchResult.ArtistItem(it) }
        songAdapter = SearchAdapter(searchResults, requireContext()) { item ->
            if (item is SearchResult.ArtistItem) {
                val intent = Intent(requireContext(), ListSong::class.java)
                intent.putExtra("id", item.artist.id)
                intent.putExtra("name", item.artist.name)
                intent.putExtra("image", item.artist.image_url)
                intent.putExtra("type", "popular_artits")
                startActivity(intent)
            }
        }
        recyclerView.adapter = songAdapter
    }

    override fun showSearchResultsForRadio(radios: List<DataPopularRadio>) {
        val searchResults = radios.map { SearchResult.RadioItem(it) }
        songAdapter = SearchAdapter(searchResults, requireContext()) { item ->
            if (item is SearchResult.RadioItem) {
                val intent = Intent(requireContext(), ListSong::class.java)
                intent.putExtra("id", item.radio.id)
                intent.putExtra("name", item.radio.name)
                intent.putExtra("image", item.radio.logo_url)
                intent.putExtra("type", "popular_radios")
                startActivity(intent)
            }
        }
        recyclerView.adapter = songAdapter
    }




    companion object {
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            SearchFragmentShow().apply {
                arguments = Bundle().apply {
                    putString("param1", param1)
                    putString("param2", param2)
                }
            }
    }
}

