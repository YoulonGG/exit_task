package com.example.studentattendancetracking

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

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

        val products = listOf(
            Product("Apple", "$1.00"),
            Product("Banana", "$0.50"),
            Product("Cherry", "$2.00"),
            Product("Date", "$3.00"),
            Product("Elderberry", "$4.00")
        )

        val listView = findViewById<ListView>(R.id.listView)
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, products)
        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->
            val selectedProduct = products[position]
            val intent = Intent(this, DetailActivity::class.java).apply {
                putExtra("PRODUCT_NAME", selectedProduct.name)
                putExtra("PRODUCT_PRICE", selectedProduct.price)
            }
            startActivity(intent)
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d("MainActivityLog", "onStart: MainActivity started")
    }

    override fun onStop() {
        super.onStop()
        Log.d("MainActivityLog", "onStop: MainActivity stopped")
    }
}