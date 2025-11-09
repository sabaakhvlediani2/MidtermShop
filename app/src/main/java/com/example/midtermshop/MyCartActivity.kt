package com.example.midtermshop

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MyCartActivity : AppCompatActivity() {

    private var quantity = 1
    private var pricePerItem = 0

    private lateinit var tvQuantity: TextView
    private lateinit var tvCartPrice: TextView
    private lateinit var tvTotal: TextView
    private lateinit var btnPlus: TextView  // Changed from Button to TextView
    private lateinit var btnMinus: TextView // Changed from Button to TextView
    private lateinit var btnPlaceOrder: Button
    private lateinit var btnBack: ImageButton
    private lateinit var btnDelete: ImageView // Changed from ImageButton to ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_cart)

        // Initialize views
        tvQuantity = findViewById(R.id.tvQuantity)
        tvCartPrice = findViewById(R.id.tvCartPrice)
        tvTotal = findViewById(R.id.tvTotal)
        btnPlus = findViewById(R.id.btnPlus)
        btnMinus = findViewById(R.id.btnMinus)
        btnPlaceOrder = findViewById(R.id.btnPlaceOrder)
        btnBack = findViewById(R.id.btnBack)
        btnDelete = findViewById(R.id.btnDelete)

        // Get price from intent
        pricePerItem = intent.getIntExtra("price", 120)

        quantity = 1
        updateDisplay()

        // Increase quantity
        btnPlus.setOnClickListener {
            quantity++
            updateDisplay()
        }

        // Decrease quantity (minimum 1)
        btnMinus.setOnClickListener {
            if (quantity > 1) {
                quantity--
                updateDisplay()
            }
        }

        // Return to ProductActivity
        btnBack.setOnClickListener {
            finish()
        }

        // Delete button - Remove item (or go back)
        btnDelete.setOnClickListener {
            finish()
        }

        // Place Order button - Go to SuccessActivity
        btnPlaceOrder.setOnClickListener {
            val intent = Intent(this, SuccessActivity::class.java)
            startActivity(intent)
        }
    }

    private fun updateDisplay() {
        val total = pricePerItem * quantity

        // Update price display
        tvCartPrice.text = "$pricePerItem$"

        // Update quantity
        tvQuantity.text = quantity.toString()

        // Update total
        tvTotal.text = "$total $"
    }
}