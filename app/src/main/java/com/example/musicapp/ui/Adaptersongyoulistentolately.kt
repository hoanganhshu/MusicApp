package com.example.musicapp.ui

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.musicapp.R
import com.example.musicapp.models.DataSong

class Adaptersongyoulistentolately(
    initialSongs: List<DataSong>,
    private val context: Context,
    private val onItemClick: (DataSong) -> Unit,
    private val onAddClick: (DataSong) -> Unit
) : RecyclerView.Adapter<Adaptersongyoulistentolately.AdaptersongHolder>() {

    // Chỉ dùng 1 danh sách duy nhất để hiển thị
    private val songs = mutableListOf<DataSong>().apply { addAll(initialSongs) }

    // Bạn có thể gọi setData(...) hoặc updateSongs(...); hai hàm này tương đương
    fun setData(newList: List<DataSong>) {
        songs.clear()
        songs.addAll(newList)
        notifyDataSetChanged()
    }

    fun updateSongs(newSongs: List<DataSong>) = setData(newSongs)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AdaptersongHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_recyclerviewsongsyoulistentolately, parent, false)
        return AdaptersongHolder(view)
    }

    override fun onBindViewHolder(holder: AdaptersongHolder, position: Int) {
        val song = songs[position]
        holder.bind(song, onItemClick, onAddClick)
    }

    override fun getItemCount(): Int = songs.size

    class AdaptersongHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val songImage: ImageView = itemView.findViewById(R.id.image_itemsongyoulistentolately)
        private val songName: TextView = itemView.findViewById(R.id.nameitemsongyoulistentolately)
        private val songDescription: TextView = itemView.findViewById(R.id.discriptionitemsongyoulistentolately)
        val add: ImageButton = itemView.findViewById(R.id.button_add)

        fun bind(
            song: DataSong,
            onItemClick: (DataSong) -> Unit,
            onAddClick: (DataSong) -> Unit
        ) {
            songName.text = song.name_song
            songDescription.text = song.genre
            Glide.with(itemView).load(song.image_url).into(songImage)

            itemView.setOnClickListener { onItemClick(song) }
            add.setOnClickListener { onAddClick(song) }
        }
    }
}
