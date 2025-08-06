package com.example.immersciar

import androidx.recyclerview.widget.RecyclerView
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView



class DownloadLibraryAdapter(private val itemList: List<DownloadLibraryItem>) :
    RecyclerView.Adapter<DownloadLibraryAdapter.DownloadLibraryViewHolder>() {

    class DownloadLibraryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val fileNameText: TextView = itemView.findViewById(R.id.fileName)
        val fileSizeText: TextView = itemView.findViewById(R.id.fileSizee)
        val downloadStatusText: TextView = itemView.findViewById(R.id.fileDownload)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DownloadLibraryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_download_library, parent, false)
        return DownloadLibraryViewHolder(view)
    }

    override fun onBindViewHolder(holder: DownloadLibraryViewHolder, position: Int) {
        val item = itemList[position]
        holder.fileNameText.text = item.fileName
        holder.fileSizeText.text = item.fileSize
        holder.downloadStatusText.text = item.downloadStatus
    }

    override fun getItemCount(): Int = itemList.size
}
