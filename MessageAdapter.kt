package com.dailyreminder

import android.view.*
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MessageAdapter(
    private val items: MutableList<String>,
    private val onLongClick: (String) -> Unit
) : RecyclerView.Adapter<MessageAdapter.VH>() {

    fun updateList(newList: List<String>) {
        items.clear()
        items.addAll(newList)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val tv = TextView(parent.context).apply {
            textSize = 16f
            setPadding(32, 24, 32, 24)
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        }
        return VH(tv)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val msg = items[position]
        holder.tv.text = "• $msg"
        holder.tv.setOnLongClickListener { onLongClick(msg); true }
    }

    override fun getItemCount() = items.size

    class VH(val tv: TextView) : RecyclerView.ViewHolder(tv)
}
