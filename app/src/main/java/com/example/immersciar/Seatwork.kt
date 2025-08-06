package com.example.immersciar

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.content.Intent


class Seatwork : AppCompatActivity() {

    @SuppressLint("MissingSuperCall")
    override fun onBackPressed() {
        val intent = Intent(this, MainMenu::class.java)
        startActivity(intent)
        finish() // closes LoginActivity
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.seatwork) // or whatever your layout file is named

        val recyclerView = findViewById<RecyclerView>(R.id.seatWorkAnswerRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Dummy data
        val seatworkList = listOf(
            SeatworkTableItem("1", "Completed", "10/10", "Done"),
            SeatworkTableItem("2", "Pending", "-", "Answer Seatwork"),
            SeatworkTableItem("3", "Completed", "8/10", "Done"),
            SeatworkTableItem("4", "Completed", "9/10", "Done")
        )

        val adapter = SeatworkTableAdapter(seatworkList)
        recyclerView.adapter = adapter

        val backBtn = findViewById<Button>(R.id.backBtn)

        backBtn.setOnClickListener {
            val intent = Intent(this, MainMenu::class.java)
            startActivity(intent)
        }

    }
}
