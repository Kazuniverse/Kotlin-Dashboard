package com.example.kotlinpertama

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.content.Intent
import android.net.Uri
import android.widget.Toast

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_second)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        sending()
        to_article()
    }

    fun to_article() {
        val btnArtic = findViewById<Button>(R.id.to_article)

        btnArtic.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }

    @SuppressLint("QueryPermissionsNeeded")
    fun sending() {
        val btnSend = findViewById<Button>(R.id.send_message)

        btnSend.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://chatgpt.com/"))

            startActivity(Intent.createChooser(intent, "Buka dengan..."))
        }
    }
}