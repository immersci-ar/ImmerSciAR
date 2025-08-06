package com.example.immersciar

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView

class SlideAdapter(private val slideList: List<SlideItem>) : RecyclerView.Adapter<SlideAdapter.SlideViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SlideViewHolder {
        val layoutResId = when (viewType) {
            0 -> R.layout.item_slide
            1 -> R.layout.item_slide2
            2 -> R.layout.item_slide3
            else -> throw IllegalArgumentException("Invalid viewType: $viewType")
        }

        val view = LayoutInflater.from(parent.context).inflate(layoutResId, parent, false)
        return SlideViewHolder(view)
    }

    override fun onBindViewHolder(holder: SlideViewHolder, position: Int) {
        // Bind data if needed
    }

    override fun getItemCount(): Int = slideList.size

    override fun getItemViewType(position: Int): Int = slideList[position].viewType

    class SlideViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView)
}
