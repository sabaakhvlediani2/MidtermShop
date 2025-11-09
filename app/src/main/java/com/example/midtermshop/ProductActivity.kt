package com.example.midtermshop

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProductActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product)

        val btnAddToCart: Button = findViewById(R.id.btnAddToCart)
        val btnCart: Button = findViewById(R.id.btnCart)
        val btnCall: Button = findViewById(R.id.btnCall)
        val btnHome: Button = findViewById(R.id.btnHome)
        val tvPrice: TextView = findViewById(R.id.tvPrice)

        // Product price
        val productPrice = 120

        tvPrice.text = "$productPrice$"

        // Add to Cart button
        btnAddToCart.setOnClickListener {
            val intent = Intent(this, MyCartActivity::class.java)
            intent.putExtra("price", productPrice)
            startActivity(intent)
        }

        // Cart button in top bar
        btnCart.setOnClickListener {
            val intent = Intent(this, MyCartActivity::class.java)
            intent.putExtra("price", productPrice)
            startActivity(intent)
        }

        // Call button
        btnCall.setOnClickListener {
        }

        // Home button
        btnHome.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
        }
    }
}