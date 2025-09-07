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
import com.example.musicapp.models.DataPopularSong

class AdapterPopularSong(private val popularsongs : List<DataPopularSong>,private val context: Context,private val onSongClick: (DataPopularSong) -> Unit):
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {
        private var listpopularsong : List<DataPopularSong> = popularsongs
    public fun setData(listpopularsong: List<DataPopularSong>){
        this.listpopularsong=listpopularsong
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return AdapterPopularSongHolder(LayoutInflater.from(parent.context).inflate(R.layout.item_recyclerviewpopularasong,parent,false))

    }

    override fun getItemCount(): Int {
      return listpopularsong.size
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        if(holder is AdapterPopularSongHolder){
            holder.bindingData(listpopularsong.get(position))
            holder.itemView.setOnClickListener(View.OnClickListener {
                onSongClick(listpopularsong.get(position))
            })

        }
    }
    public class AdapterPopularSongHolder constructor(itemView: View) : RecyclerView.ViewHolder(itemView){
        private val imageUrl : ImageView = itemView.findViewById(R.id.image_popularsong)
        private val text : TextView=itemView.findViewById(R.id.text_singer_name_itempopularsong)

        fun bindingData(song : DataPopularSong){
            Glide.with(itemView).load(song.image_url).into(imageUrl)
            text.text=song.name_song

        }
    }
}