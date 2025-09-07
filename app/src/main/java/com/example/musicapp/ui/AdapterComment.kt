package com.example.musicapp.ui

import DataComment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.musicapp.R

class CommentAdapter(private val comments: MutableList<DataComment>) :
    RecyclerView.Adapter<CommentAdapter.CommentAdapterHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CommentAdapterHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_comment, parent, false)
        return CommentAdapterHolder(view)
    }

    override fun onBindViewHolder(holder: CommentAdapterHolder, position: Int) {
        val comment = comments[position]
        holder.bindingData(comment)
    }

    override fun getItemCount(): Int = comments.size

    fun addComment(comment: DataComment) {
        comments.add(comment)
        notifyItemInserted(comments.size - 1)
    }

    class CommentAdapterHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val userName: TextView = itemView.findViewById(R.id.tvUserName)
        private val message: TextView = itemView.findViewById(R.id.tvMessage)

        fun bindingData(comment: DataComment) {
            userName.text = comment.userName
            message.text = comment.message
        }
    }
}
