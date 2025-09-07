package com.example.musicapp

import RecentSongsManager
import SearchResult
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.musicapp.models.DataSong
import com.example.musicapp.ui.SearchAdapter


class RecentlyActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var recentAdapter: SearchAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recently)

        recyclerView = findViewById(R.id.recyclerViewRecently)
        recyclerView.layoutManager = LinearLayoutManager(this)


        val recentSongs: List<DataSong> = RecentSongsManager.getRecentSongs(this)

        val searchResults = recentSongs.map { SearchResult.SongItem(it) }
        recentAdapter = SearchAdapter(searchResults, this) { item ->
            if (item is SearchResult.SongItem) {
                // mở NowPlayingActivity khi click bài hát
                val intent = android.content.Intent(this, com.example.musicapp.ui.NowPlayingActivity::class.java)
                intent.putExtra("song_name", item.song.name_song)
                intent.putExtra("song_image", item.song.image_url)
                intent.putExtra("lyrics", item.song.lyrics)
                intent.putExtra("discription", item.song.discription)
                startActivity(intent)
            }
        }

        recyclerView.adapter = recentAdapter

        val toolbar = findViewById<Toolbar>(R.id.toolbar_recent)
        setSupportActionBar(toolbar)


        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.navigationIcon?.setTint(ContextCompat.getColor(this, android.R.color.white))


        toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }
    }

