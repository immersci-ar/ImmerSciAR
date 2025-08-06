package com.example.immersciar

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import android.text.InputType
import android.widget.EditText
import android.widget.ImageView

class Login : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.login)


        val btnSignUp = findViewById<Button>(R.id.signUpButton)
        val btnSignIn = findViewById<Button>(R.id.signInButton)
        val passwordInput = findViewById<EditText>(R.id.passwordInput)
        val eyeIconConfirm = findViewById<ImageView>(R.id.eyeIconConfirm)
        var passwordVisible = false

        eyeIconConfirm.setOnClickListener {
            if(passwordVisible) {
                passwordInput.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                eyeIconConfirm.setImageResource(R.drawable.hide)
            }
            else {
                passwordInput.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                eyeIconConfirm.setImageResource(R.drawable.view)
            }

            passwordInput.setSelection(passwordInput.text.length)
            passwordVisible = !passwordVisible
        }

        btnSignUp.setOnClickListener {
            val intent = Intent(this, Register::class.java)
            startActivity(intent)
        }

        btnSignIn.setOnClickListener {
            val intent = Intent(this, MainMenu::class.java)
            startActivity(intent)
        }

    }
    
    @SuppressLint("MissingSuperCall")
    override fun onBackPressed() {
        val intent = Intent(this, Welcome::class.java)
        startActivity(intent)
        finish() // closes LoginActivity
    }

}


