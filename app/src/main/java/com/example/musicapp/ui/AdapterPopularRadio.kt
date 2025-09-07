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
import com.example.musicapp.models.DataPopularRadio

class AdapterPopularRadio(private var popularRadio: List<DataPopularRadio>,private var context: Context,private val onRadioClick: (DataPopularRadio) -> Unit) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {
        private var listPopularRadio : List<DataPopularRadio> = popularRadio

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return AdapterPopularRadioViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.item_recyclerviewpopularradio,parent,false))

    }

    override fun getItemCount(): Int {
        return popularRadio.size

    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        if(holder is AdapterPopularRadioViewHolder){
            holder.bindingData(listPopularRadio.get(position))
            holder.itemView.setOnClickListener(View.OnClickListener {
                onRadioClick(listPopularRadio.get(position))
            })

        }


    }
    public class AdapterPopularRadioViewHolder constructor(itemView : View) : RecyclerView.ViewHolder(itemView){

            private val imageUrl : ImageView = itemView.findViewById(R.id.image_popularradio)
            private val text : TextView =itemView.findViewById(R.id.text_album_name_itempopularradio)

            fun bindingData(radio : DataPopularRadio){
                Glide.with(itemView).load(radio.logo_url).into(imageUrl)
                text.text=radio.name


        }

    }
}