package com.example.immersciar

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment

class ProfileFragment : Fragment(R.layout.fragment_profile) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val logOutBtn = view.findViewById<Button>(R.id.logOutBtn)

        logOutBtn.setOnClickListener {
            AlertDialog.Builder(requireContext())
                .setTitle("Logout your Account")
                .setMessage("Are you sure you want to Logout?")
                .setPositiveButton("Yes") { _, _ ->
                    val intent = Intent(requireContext(), Welcome::class.java)
                    startActivity(intent)
                }
                .setNegativeButton("No", null)
                .show()
        }

        val items = listOf("Mr. Santos", "Ms. Reyes", "Dr. Gomez", "Prof. Tan")
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, items)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        val spinner: Spinner = view.findViewById(R.id.dropDownScienceTeacher)
        spinner.adapter = adapter

    }
}
