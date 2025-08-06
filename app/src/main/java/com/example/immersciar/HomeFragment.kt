package com.example.immersciar

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.appcompat.app.AppCompatActivity


class HomeFragment : Fragment(R.layout.fragment_home) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView = view.findViewById<RecyclerView>(R.id.seatworkRecyclerView)
        val announcementTextView = view.findViewById<TextView>(R.id.announcementDynamic)
        val seatWorkBtn = view.findViewById<Button>(R.id.seatWorkButton)
        val downloadLibraryBtn = view.findViewById<Button>(R.id.downloadLibraryButton)

        seatWorkBtn.setOnClickListener {
            val intent = Intent(requireContext(), Seatwork::class.java)
            startActivity(intent)
        }

        downloadLibraryBtn.setOnClickListener {
            val intent = Intent(requireContext(), DownloadLibrary::class.java)
            startActivity(intent)
        }


        // Set the announcement text
        announcementTextView.text = "There will be no classes today, since Sir Marvin will be travelling from Monday till Thursday."
        announcementTextView.isSelected = true

        // Prepare seatwork data
        val seatworkList = listOf(
            SeatworkItem("Seatwork #1", "July 26, 2025 9:00 AM", "10/10"),
            SeatworkItem("Seatwork #2", "July 27, 2025 10:00 AM", "9/10"),
            SeatworkItem("Seatwork #3", "July 27, 2025 10:00 AM", "9/10"),
            SeatworkItem("Seatwork #4", "July 27, 2025 10:00 AM", "9/10"),
            SeatworkItem("Seatwork #5", "July 27, 2025 10:00 AM", "9/10"),
            SeatworkItem("Seatwork #6", "July 27, 2025 10:00 AM", "9/10"),
            SeatworkItem("Seatwork #7", "July 27, 2025 10:00 AM", "9/10"),
            SeatworkItem("Seatwork #8", "July 27, 2025 10:00 AM", "9/10"),
            SeatworkItem("Seatwork #9", "July 27, 2025 10:00 AM", "9/10"),
            SeatworkItem("Seatwork #10", "July 27, 2025 10:00 AM", "9/10"),
        )

        // Setup RecyclerView
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = SeatworkAdapter(seatworkList)


    }
}
