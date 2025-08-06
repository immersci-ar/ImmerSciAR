package com.example.immersciar

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class DownloadLibrary : AppCompatActivity() {

    @SuppressLint("MissingSuperCall")
    override fun onBackPressed() {
        val intent = Intent(this, MainMenu::class.java)
        startActivity(intent)
        finish() // closes LoginActivity
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.download_library) // make sure the layout file exists

        val recyclerView = findViewById<RecyclerView>(R.id.downloadLibraryRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val itemList = listOf(
            DownloadLibraryItem("Chapter1.pdf", "5 MB", "Downloaded"),
            DownloadLibraryItem("Video_Lecture.mp4", "120 MB", "Pending"),
            DownloadLibraryItem("Botany_Slides.ppt", "8 MB", "Downloaded")
        )

        val adapter = DownloadLibraryAdapter(itemList)
        recyclerView.adapter = adapter

        val backBtn = findViewById<Button>(R.id.backBtn)

        backBtn.setOnClickListener {
            val intent = Intent(this, MainMenu::class.java)
            startActivity(intent)
        }
    }
}
