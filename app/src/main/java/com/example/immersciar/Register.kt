package com.example.immersciar

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class Register : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.register)

        val btnSignIn = findViewById<Button>(R.id.signInButton)

        btnSignIn.setOnClickListener {
            val intent = Intent(this, Login::class.java)
            startActivity(intent)
        }

        val btnRegister = findViewById<Button>(R.id.registerButton)
        val regPasswordInput = findViewById<EditText>(R.id.regPasswordInput)
        val regEyeIcon = findViewById<ImageView>(R.id.regEyeIcon)
        val regConfirmPasswordInput = findViewById<EditText>(R.id.regConfirmPasswordInput)
        val regConfirmEyeIcon = findViewById<ImageView>(R.id.regConfirmEyeIcon)
        var passwordVisible = false


        regEyeIcon.setOnClickListener {
            if(passwordVisible) {
                regPasswordInput.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                regConfirmPasswordInput.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                regEyeIcon.setImageResource(R.drawable.hide)
                regConfirmEyeIcon.setImageResource(R.drawable.hide)
            }
            else {
                regPasswordInput.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                regConfirmPasswordInput.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                regEyeIcon.setImageResource(R.drawable.view)
                regConfirmEyeIcon.setImageResource(R.drawable.view)
            }

            regPasswordInput.setSelection(regPasswordInput.text.length)
            regConfirmPasswordInput.setSelection(regConfirmPasswordInput.text.length)
            passwordVisible = !passwordVisible
        }

        regConfirmEyeIcon.setOnClickListener {
            if(passwordVisible) {
                regPasswordInput.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                regConfirmPasswordInput.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                regEyeIcon.setImageResource(R.drawable.hide)
                regConfirmEyeIcon.setImageResource(R.drawable.hide)
            }
            else {
                regPasswordInput.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                regConfirmPasswordInput.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                regEyeIcon.setImageResource(R.drawable.view)
                regConfirmEyeIcon.setImageResource(R.drawable.view)
            }

            regPasswordInput.setSelection(regPasswordInput.text.length)
            regConfirmPasswordInput.setSelection(regConfirmPasswordInput.text.length)
            passwordVisible = !passwordVisible
        }

        btnRegister.setOnClickListener {
            val intent = Intent(this, Login::class.java)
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