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
import com.example.musicapp.models.DataPopularArtist

class AdapterPopularArtist(private val popularArtist: List<DataPopularArtist>,private val context: Context,private val onArtistClick: (DataPopularArtist) -> Unit) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {
        private val listpopularArtist : List<DataPopularArtist> = popularArtist
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return AdapterPopularArtist.AdapterPopularArtistHoler(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_recyclerviewpopularartist, parent, false)
        )


    }

    override fun getItemCount(): Int {
        return listpopularArtist.size
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val artist = listpopularArtist.get(position)
        if(holder is AdapterPopularArtist.AdapterPopularArtistHoler){
            holder.bindingData(listpopularArtist.get(position))
            holder.itemView.setOnClickListener(View.OnClickListener {
                onArtistClick(artist)
            })


        }

    }
    public class AdapterPopularArtistHoler constructor(itemView : View) : RecyclerView.ViewHolder(itemView){

        private val imageUrl : ImageView = itemView.findViewById(R.id.image_itempopularartist)
        private val text : TextView =itemView.findViewById(R.id.text_album_name_itempopularartist)

        fun bindingData(listpopularArtist: DataPopularArtist){
            Glide.with(itemView).load(listpopularArtist.image_url).into(imageUrl)
            text.text=listpopularArtist.name


        }

    }
}