package com.example.lesson1

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.EditText
import androidx.core.net.toUri

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val button = findViewById<Button>(R.id.button)
        button.setOnClickListener {
            val textPass = findViewById<EditText>(R.id.editTextText).text.toString()
            if (textPass.isEmpty()) return@setOnClickListener
            val intent = Intent(this, MainActivity2::class.java)
            intent.putExtra("key_text", textPass)
            startActivity(intent)
        }
        val btnCall = findViewById<Button>(R.id.btnCall)
        btnCall.setOnClickListener {
            val phoneNumber = findViewById<EditText>(R.id.editTextText).text.toString()
            if (phoneNumber.isEmpty()) return@setOnClickListener
            val intent = Intent(Intent.ACTION_DIAL)
            intent.data = "tel:$phoneNumber".toUri()
            startActivity(intent)

        }
        val btnShare = findViewById<Button>(R.id.btnShare)
        btnShare.setOnClickListener {
            val textShare = findViewById<EditText>(R.id.editTextText).text.toString()
            if (textShare.isEmpty()) return@setOnClickListener
            val intent = Intent(Intent.ACTION_SEND)

            intent.type = "text/plain"
            intent.putExtra(Intent.EXTRA_TEXT, textShare)

            startActivity(Intent.createChooser(intent, "Поделиться через..."))
        }
    }
}