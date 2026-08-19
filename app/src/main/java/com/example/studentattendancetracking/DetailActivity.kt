package com.example.studentattendancetracking

import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val name = intent.getStringExtra("PRODUCT_NAME")
        val price = intent.getStringExtra("PRODUCT_PRICE")

        val tvName = findViewById<TextView>(R.id.tvProductName)
        val tvPrice = findViewById<TextView>(R.id.tvProductPrice)

        tvName.text = name ?: ""
        tvPrice.text = price ?: ""
    }

    override fun onStart() {
        super.onStart()
        Log.d("DetailActivityLog", "onStart: DetailActivity started")
    }

    override fun onStop() {
        super.onStop()
        Log.d("DetailActivityLog", "onStop: DetailActivity stopped")
    }
}
