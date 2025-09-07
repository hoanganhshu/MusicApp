package com.example.musicapp.ui

import androidx.recyclerview.widget.DiffUtil
import com.example.musicapp.models.DataPlaylist

class PlaylistDiffCallback(
    private val oldList: List<DataPlaylist>,
    private val newList: List<DataPlaylist>
) : DiffUtil.Callback() {

    override fun getOldListSize(): Int = oldList.size

    override fun getNewListSize(): Int = newList.size

    override fun areItemsTheSame(oldItemPosition: Int, newItemPosition: Int): Boolean {

        return oldList[oldItemPosition].id == newList[newItemPosition].id
    }

    override fun areContentsTheSame(oldItemPosition: Int, newItemPosition: Int): Boolean {

        return oldList[oldItemPosition] == newList[newItemPosition]
    }
}
