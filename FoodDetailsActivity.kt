package com.example.swiggycloneapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class FoodDetailsActivity : AppCompatActivity() {

    private lateinit var tvFoodName: TextView
    private lateinit var tvFoodDescription: TextView
    private lateinit var tvFoodPrice: TextView
    private lateinit var btnAddToCart: Button

    private var foodName: String = ""
    private var foodDescription: String = ""
    private var foodPrice: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_food_details)

        tvFoodName = findViewById(R.id.tvFoodName)
        tvFoodDescription = findViewById(R.id.tvFoodDescription)
        tvFoodPrice = findViewById(R.id.tvFoodPrice)
        btnAddToCart = findViewById(R.id.btnAddToCart)

        foodName = intent.getStringExtra("foodName") ?: ""
        foodDescription = intent.getStringExtra("foodDescription") ?: ""
        foodPrice = intent.getIntExtra("foodPrice", 0)

        tvFoodName.text = foodName
        tvFoodDescription.text = foodDescription
        tvFoodPrice.text = "Price: ₹$foodPrice"

        btnAddToCart.setOnClickListener {
            val intent = Intent(this, CartActivity::class.java)
            intent.putExtra("foodName", foodName)
            intent.putExtra("foodPrice", foodPrice)
            startActivity(intent)
        }
    }
}