package com.example.kotlinpertama

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.kotlinpertama.fragment.FirstFragment
import android.annotation.SuppressLint

class MainActivity : AppCompatActivity() {
    @SuppressLint("CommitTransaction")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnClick()
    }

    fun btnClick() {
        val numView: TextView = findViewById(R.id.text_value)
        val btnInc: Button = findViewById(R.id.btn_count)
        val editText: EditText = findViewById(R.id.input_text)
        val editTitle = findViewById<EditText>(R.id.input_title)
        val judul = findViewById<TextView>(R.id.textView)

        btnInc.setOnClickListener {
            val title = editTitle.text.toString()
            judul.text = title;
            val text = editText.text.toString()
            numView.text = text;
        }
    }
}