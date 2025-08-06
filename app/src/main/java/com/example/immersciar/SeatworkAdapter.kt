package com.example.immersciar

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class SeatworkAdapter(private val seatworkList: List<SeatworkItem>) :
    RecyclerView.Adapter<SeatworkAdapter.SeatworkViewHolder>() {

    class SeatworkViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val seatworkNumber: TextView = itemView.findViewById(R.id.seatworkNumberData)
        val submissionTime: TextView = itemView.findViewById(R.id.submissionTimeData)
        val score: TextView = itemView.findViewById(R.id.scoreData)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SeatworkViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.maintable, parent, false)
        return SeatworkViewHolder(view)
    }

    override fun onBindViewHolder(holder: SeatworkViewHolder, position: Int) {
        val item = seatworkList[position]
        holder.seatworkNumber.text = item.seatworkNumber
        holder.submissionTime.text = item.submissionDate
        holder.score.text = item.score
    }

    override fun getItemCount(): Int = seatworkList.size
}
