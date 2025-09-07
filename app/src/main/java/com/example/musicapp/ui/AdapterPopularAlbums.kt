package com.example.musicapp.ui

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.musicapp.R
import com.example.musicapp.models.DataPopularAlbum

class AdapterPopularAlbums(private var listPopularAlbums: List<DataPopularAlbum>,private var context: Context,private val onAlbumClick: (DataPopularAlbum) -> Unit ) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {
        private val popularAlbums : List<DataPopularAlbum> = listPopularAlbums
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return AdapterPopularAlbums.AdapterPopularAlbumHolder(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_recyclerviewpopularalbum, parent, false)
        )


    }

    override fun getItemCount(): Int {
        return popularAlbums.size


    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        if(holder is AdapterPopularAlbumHolder){
            val album =popularAlbums.get(position)
            holder.bindingData(popularAlbums.get(position))
            holder.itemView.setOnClickListener {
                onAlbumClick(album)
            }
        }

    }
    public class AdapterPopularAlbumHolder constructor(itemView: View) : RecyclerView.ViewHolder(itemView){
        private val imageUrl : ImageView = itemView.findViewById(R.id.image_popularalbum)
        private val text : TextView =itemView.findViewById(R.id.text_album_name_popularalbum)
        private val discription : TextView=itemView.findViewById(R.id.text_album_singer_itempopularalbum)

        fun bindingData(popularAlbum: DataPopularAlbum){
            Glide.with(itemView).load(popularAlbum.image_url).into(imageUrl)
            text.text=popularAlbum.name
            discription.text=popularAlbum.discription

        }
    }
}