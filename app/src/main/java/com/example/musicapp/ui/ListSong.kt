package com.example.musicapp.ui

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.musicapp.R
import com.example.musicapp.models.DataSong

class ListSong : AppCompatActivity(),ListsongContract  {
    private lateinit var btnBack: ImageView

    private lateinit var btnAdd: ImageView
    private lateinit var btnDownload: ImageView
    private lateinit var btnMore: ImageView

    private lateinit var playlistImage: ImageView

    private lateinit var textPlaylistTitle: TextView
    private lateinit var textPlaylistDescription: TextView

    private lateinit var searchView: SearchView

    private lateinit var recyclerView: RecyclerView
    private lateinit var presenter: ListsongPresenter
    private lateinit var songAdapter: Adaptersongyoulistentolately

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list_song)

        // Ánh xạ các view
        btnBack = findViewById(R.id.btn_back_listsong)

        btnAdd = findViewById(R.id.btn_add_listsong)
        btnDownload = findViewById(R.id.btn_downloading_listsong)
        btnMore = findViewById(R.id.btn_more_listsong)

        playlistImage = findViewById(R.id.playlist_image_songlist)

        textPlaylistTitle = findViewById(R.id.name_album_songlist)
        textPlaylistDescription = findViewById(R.id.discription_album_songlist)

        searchView = findViewById(R.id.searchviewfragment)

        recyclerView = findViewById(R.id.recyclerview_songlist)
        presenter= ListsongPresenter(this,ListsongModel())


        btnBack.setOnClickListener(View.OnClickListener {
            songAdapter.setData(emptyList())
            finish()
        })
        val nameplaylist=intent.getStringExtra("name")
        val idplaylist=intent.getIntExtra("id",0)
        val imageplaylist=intent.getStringExtra("image")
        val type=intent.getStringExtra("type")
        recyclerView.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)

        presenter.loadListsong(idplaylist,type)
        Glide.with(this).load(imageplaylist).into(playlistImage)
        textPlaylistTitle.text="Tuyển tập của " + nameplaylist
        if(type=="popular_artits"){
            presenter.loadListpopularartist(idplaylist,type)
        }
        if(type=="popular_radios"){

            presenter.loadListpopularradio(idplaylist,type)
        }
        if(type=="popular_albums"){
            presenter.loadListpopularalbum(idplaylist,type)
        }
        if(type=="popular_songs"){
            presenter.loadListsong(idplaylist,type)
        }







    }

    override fun showSongs(songs: List<DataSong>?) {


        songAdapter = songs?.let {
            Adaptersongyoulistentolately(
                it,
                this,
                onItemClick = { _ -> },   // callback rỗng
                onAddClick = { _ -> }     // callback rỗng
            )
        }!!

        recyclerView.adapter = songAdapter

    }

    override fun showSongsByAlbum(songs: List<DataSong>?) {
        songAdapter = songs?.let {
            Adaptersongyoulistentolately(
                it,
                this,
                onItemClick = { _ -> },   // callback rỗng
                onAddClick = { _ -> }     // callback rỗng
            )
        }!!
        recyclerView.adapter = songAdapter
    }

    override fun showSongsByRadio(songs: List<DataSong>?) {
        songAdapter = songs?.let {
            Adaptersongyoulistentolately(
                it,
                this,
                onItemClick = { _ -> },   // callback rỗng
                onAddClick = { _ -> }     // callback rỗng
            )
        }!!
        recyclerView.adapter = songAdapter
    }

    override fun showSongsByArtist(songs: List<DataSong>?) {
        songAdapter = songs?.let {
            Adaptersongyoulistentolately(
                it,
                this,
                onItemClick = { _ -> },   // callback rỗng
                onAddClick = { _ -> }     // callback rỗng
            )
        }!!
        recyclerView.adapter = songAdapter
    }
}