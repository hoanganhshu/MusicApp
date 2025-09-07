package com.example.musicapp.ui

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.musicapp.R
import com.example.musicapp.models.DataPlaylist

class PlaylistAdapter(private var playlist : List<DataPlaylist>, private val context: Context, private val onItemClick: (DataPlaylist) -> Unit ):
    RecyclerView.Adapter<RecyclerView.ViewHolder>()
{
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_playlist, parent, false)
        return PlaylistViewHolder(view)
    }

    override fun getItemCount(): Int {
        return playlist.size

    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        if(holder is PlaylistAdapter.PlaylistViewHolder){
            holder.bind(playlist.get(position))
            holder.itemView.setOnClickListener {
                onItemClick(playlist.get(position))   // gọi callback
            }
        }

    }
    inner class PlaylistViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val name = itemView.findViewById<TextView>(R.id.name_playlist)
        private val image = itemView.findViewById<ImageView>(R.id.image_playlist)

        fun bind(data: DataPlaylist) {
            name.text = data.name
            Glide.with(itemView).load(data.image_url ?: R.drawable.sealife).into(image)
        }

    }
    fun updatePlaylist(newList: List<DataPlaylist>) {
        val diffCallback = PlaylistDiffCallback(playlist, newList)
        val diffResult = DiffUtil.calculateDiff(diffCallback)

        playlist = newList
        diffResult.dispatchUpdatesTo(this@PlaylistAdapter)
    }


}