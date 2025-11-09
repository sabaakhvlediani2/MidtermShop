package com.example.midtermshop

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class ProductActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product)

        val btnAddToCart: Button = findViewById(R.id.btnAddToCart)
        val btnCart: CardView = findViewById(R.id.btnCart)  // Changed from Button to CardView
        val btnCall: CardView = findViewById(R.id.btnCall)  // Changed from Button to CardView
        val btnHome: CardView = findViewById(R.id.btnHome)  // Changed from Button to CardView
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
            // TODO: Add call functionality
        }

        // Home button
        btnHome.setOnClickListener {
            val intent = Intent(this, CartActivity::class.java)  // Changed to CartActivity (launcher)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
        }
    }
}