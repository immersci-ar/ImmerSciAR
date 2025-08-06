package com.example.immersciar

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import me.relex.circleindicator.CircleIndicator3

class Welcome : AppCompatActivity() {

    private lateinit var viewPager: ViewPager2
    private lateinit var slideAdapter: SlideAdapter
    private val handler = Handler(Looper.getMainLooper())
    private var slideRunnable: Runnable? = null

    private val slideList = listOf(
        SlideItem(0), // item_slide_one.xml
        SlideItem(1), // item_slide_two.xml
        SlideItem(2)  // item_slide_three.xml
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.welcome)

        viewPager = findViewById(R.id.carousel)

        slideAdapter = SlideAdapter(slideList)
        viewPager.adapter = slideAdapter
        viewPager.orientation = ViewPager2.ORIENTATION_HORIZONTAL

        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val btnGuest = findViewById<Button>(R.id.btnGuest)

        btnLogin.setOnClickListener {
            val intent = Intent(this, Login::class.java)
            startActivity(intent)
        }

        btnRegister.setOnClickListener {
            val intent = Intent(this, Register::class.java)
            startActivity(intent)
        }

        btnGuest.setOnClickListener {
            val intent = Intent(this, MainMenu::class.java)
            startActivity(intent)
        }


        // Connect indicator
        val indicator = findViewById<CircleIndicator3>(R.id.indicator)
        indicator.setViewPager(viewPager)

        // Auto-slide
        slideRunnable = object : Runnable {
            override fun run() {
                val nextItem = (viewPager.currentItem + 1) % slideList.size
                viewPager.setCurrentItem(nextItem, true)
                handler.postDelayed(this, 3000)
            }
        }
    }

    override fun onResume() {
        super.onResume()
        slideRunnable?.let { handler.postDelayed(it, 3000) }
    }

    override fun onPause() {
        super.onPause()
        handler.removeCallbacks(slideRunnable!!)
    }


    override fun onBackPressed() {
        AlertDialog.Builder(this)
            .setTitle("Exit App")
            .setMessage("Are you sure you want to exit?")
            .setPositiveButton("Yes") { _, _ ->
                finishAffinity()
            }
            .setNegativeButton("No", null)
            .show()
    }


}
