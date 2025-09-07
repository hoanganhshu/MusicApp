package com.example.musicapp.ui


import SearchResult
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
import com.example.musicapp.models.DataPopularArtist
import com.example.musicapp.models.DataPopularRadio
import com.example.musicapp.models.DataSong

class SearchAdapter(private var items : List<SearchResult>,private var context: Context, private val onItemClick: (SearchResult) -> Unit): RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        private const val TYPE_SONG = 0
        private const val TYPE_ALBUM = 1
        private const val TYPE_ARTIST = 2
        private const val TYPE_RADIO = 3
    }


    override fun getItemViewType(position: Int): Int {
        return when (items[position]) {
            is SearchResult.SongItem -> TYPE_SONG
            is SearchResult.AlbumItem -> TYPE_ALBUM
            is SearchResult.ArtistItem -> TYPE_ARTIST
            is SearchResult.RadioItem -> TYPE_RADIO

            else -> {
                return TYPE_SONG
            }
        }}
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {


        val inflater = LayoutInflater.from(context)
        return when (viewType) {
            TYPE_SONG -> SongViewHolder(inflater.inflate(R.layout.item_recyclerviewsongsyoulistentolately, parent, false))
            TYPE_ALBUM -> AlbumViewHolder(inflater.inflate(R.layout.item_recyclerviewsongsyoulistentolately, parent, false))
            TYPE_ARTIST -> ArtistViewHolder(inflater.inflate(R.layout.item_recyclerviewsongsyoulistentolately, parent, false))
            TYPE_RADIO -> RadioViewHolder(inflater.inflate(R.layout.item_recyclerviewsongsyoulistentolately, parent, false))
            else -> throw IllegalArgumentException("Unknown viewType")
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {

        when (val item = items.get(position)) {
            is SearchResult.SongItem -> (holder as SongViewHolder).bind(item.song)
            is SearchResult.AlbumItem -> (holder as AlbumViewHolder).bind(item.album)
            is SearchResult.ArtistItem -> (holder as ArtistViewHolder).bind(item.artist)
            is SearchResult.RadioItem -> (holder as RadioViewHolder).bind(item.radio)
            else -> {}
        }
        holder.itemView.setOnClickListener {
            onItemClick(items.get(position))
        }
    }

    override fun getItemCount(): Int {
        return items.size
    }


    public class AdaptersongHolder constructor(itemview: View) : RecyclerView.ViewHolder(itemview){
        val songImage: ImageView = itemView.findViewById(R.id.image_itemsongyoulistentolately)
        val songName: TextView = itemView.findViewById(R.id.nameitemsongyoulistentolately)
        val songDescription: TextView = itemView.findViewById(R.id.discriptionitemsongyoulistentolately)
        fun bindingData(song: DataSong){
            songName.text=song.name_song
            Glide.with(itemView).load(song.image_url).into(songImage)
            songDescription.text=song.genre


        }
}     class SongViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val image: ImageView = itemView.findViewById(R.id.image_itemsongyoulistentolately)
        private val name: TextView = itemView.findViewById(R.id.nameitemsongyoulistentolately)
        val songDescription: TextView = itemView.findViewById(R.id.discriptionitemsongyoulistentolately)

        fun bind(song: DataSong) {
            name.text = song.name_song
            songDescription.text=song.genre
            Glide.with(itemView).load(song.image_url).into(image)
        }
    }

    // ViewHolder cho Album
    class AlbumViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val image: ImageView = itemView.findViewById(R.id.image_itemsongyoulistentolately)
        private val title: TextView = itemView.findViewById(R.id.nameitemsongyoulistentolately)

        fun bind(album: DataPopularAlbum) {
            title.text = album.name
            Glide.with(itemView).load(album.image_url).into(image)
        }
    }

    // ViewHolder cho Artist
    class ArtistViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val image: ImageView = itemView.findViewById(R.id.image_itemsongyoulistentolately)
        private val name: TextView = itemView.findViewById(R.id.nameitemsongyoulistentolately)

        fun bind(artist: DataPopularArtist) {
            name.text = artist.name
            Glide.with(itemView).load(artist.image_url).into(image)
        }
    }

    // ViewHolder cho Radio
    class RadioViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val image: ImageView = itemView.findViewById(R.id.image_itemsongyoulistentolately)
        private val name: TextView = itemView.findViewById(R.id.nameitemsongyoulistentolately)

        fun bind(radio: DataPopularRadio) {
            name.text = radio.name
            Glide.with(itemView).load(radio.logo_url).into(image)
        }
    }
}

