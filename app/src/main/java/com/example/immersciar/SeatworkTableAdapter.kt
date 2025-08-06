package com.example.immersciar

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class SeatworkTableAdapter(private val seatworkList: List<SeatworkTableItem>) :
    RecyclerView.Adapter<SeatworkTableAdapter.SeatworkTableViewHolder>() {

    inner class SeatworkTableViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val numberText: TextView = itemView.findViewById(R.id.seatworkNumberAnswer)
        val statusText: TextView = itemView.findViewById(R.id.statusAnswer)
        val scoreText: TextView = itemView.findViewById(R.id.scoreAnswer)
        val answerText: TextView = itemView.findViewById(R.id.answerAnswer)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SeatworkTableViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.seatwork_answer_item, parent, false)
        return SeatworkTableViewHolder(view)
    }

    override fun onBindViewHolder(holder: SeatworkTableViewHolder, position: Int) {
        val item = seatworkList[position]
        holder.numberText.text = item.seatworkNumberAnswer
        holder.statusText.text = item.statusAnswer
        holder.scoreText.text = item.scoreAnswer
        holder.answerText.text = item.answerAnswer
    }

    override fun getItemCount(): Int = seatworkList.size
}
