package com.example.swiggycloneapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CartActivity : AppCompatActivity() {

    private lateinit var recyclerViewCart: RecyclerView
    private lateinit var tvSubtotal: TextView
    private lateinit var tvDelivery: TextView
    private lateinit var tvGrandTotal: TextView
    private lateinit var btnPlaceOrder: Button
    private lateinit var cartAdapter: CartAdapter

    private val deliveryCharge = 40

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        recyclerViewCart = findViewById(R.id.recyclerViewCart)
        tvSubtotal = findViewById(R.id.tvSubtotal)
        tvDelivery = findViewById(R.id.tvDelivery)
        tvGrandTotal = findViewById(R.id.tvGrandTotal)
        btnPlaceOrder = findViewById(R.id.btnPlaceOrder)

        cartAdapter = CartAdapter(CartManager.cartList) {
            updateBill()
        }

        recyclerViewCart.layoutManager = LinearLayoutManager(this)
        recyclerViewCart.adapter = cartAdapter

        updateBill()

        btnPlaceOrder.setOnClickListener {
            if (CartManager.cartList.isEmpty()) {
                Toast.makeText(this, "Cart is empty", Toast.LENGTH_SHORT).show()
            } else {
                CartManager.clear()
                startActivity(Intent(this, OrderSuccessActivity::class.java))
                finish()
            }
        }
    }

    private fun updateBill() {
        val subtotal = CartManager.getTotal()
        val delivery = if (subtotal == 0) 0 else deliveryCharge
        val grandTotal = subtotal + delivery

        tvSubtotal.text = "Subtotal: ₹$subtotal"
        tvDelivery.text = "Delivery Charge: ₹$delivery"
        tvGrandTotal.text = "Grand Total: ₹$grandTotal"
    }
}