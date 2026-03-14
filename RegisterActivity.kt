package com.example.studenthelper

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val name = findViewById<EditText>(R.id.nameInput)
        val email = findViewById<EditText>(R.id.emailInput)
        val password = findViewById<EditText>(R.id.passwordInput)
        val button = findViewById<Button>(R.id.registerBtn)

        button.setOnClickListener {

            if(name.text.isEmpty() || email.text.isEmpty() || password.text.isEmpty()){

                Toast.makeText(this,"Барлық өрістерді толтырыңыз",Toast.LENGTH_SHORT).show()

            } else {

                val intent = Intent(this, TaskActivity::class.java)
                startActivity(intent)

            }

        }

    }
}