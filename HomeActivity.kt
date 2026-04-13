package com.example.swiggycloneapp

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HomeActivity : AppCompatActivity() {

    private lateinit var recyclerViewFoods: RecyclerView
    private lateinit var etSearch: EditText
    private lateinit var btnCart: Button
    private lateinit var btnLogout: Button
    private lateinit var tvCartBadge: TextView

    private lateinit var btnAll: Button
    private lateinit var btnBurgerCategory: Button
    private lateinit var btnPizzaCategory: Button
    private lateinit var btnBiryaniCategory: Button
    private lateinit var btnDosaCategory: Button

    private lateinit var adapter: FoodAdapter
    private lateinit var sharedPreferences: SharedPreferences

    private lateinit var foodList: ArrayList<FoodItem>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        recyclerViewFoods = findViewById(R.id.recyclerViewFoods)
        etSearch = findViewById(R.id.etSearch)
        btnCart = findViewById(R.id.btnCart)
        btnLogout = findViewById(R.id.btnLogout)
        tvCartBadge = findViewById(R.id.tvCartBadge)

        btnAll = findViewById(R.id.btnAll)
        btnBurgerCategory = findViewById(R.id.btnBurgerCategory)
        btnPizzaCategory = findViewById(R.id.btnPizzaCategory)
        btnBiryaniCategory = findViewById(R.id.btnBiryaniCategory)
        btnDosaCategory = findViewById(R.id.btnDosaCategory)

        sharedPreferences = getSharedPreferences("UserData", MODE_PRIVATE)

        foodList = arrayListOf(
            FoodItem("Burger", "Cheesy burger with fresh veggies", 120, R.drawable.burger),
            FoodItem("Pizza", "Delicious pizza with toppings", 250, R.drawable.pizza),
            FoodItem("Biryani", "Spicy biryani full of flavor", 180, R.drawable.biryani),
            FoodItem("Dosa", "Crispy dosa with chutney", 90, R.drawable.dosa)
        )

        adapter = FoodAdapter(foodList) {
            updateCartBadge()
        }

        recyclerViewFoods.layoutManager = LinearLayoutManager(this)
        recyclerViewFoods.adapter = adapter

        updateCartBadge()

        btnCart.setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }

        btnLogout.setOnClickListener {
            sharedPreferences.edit().clear().apply()
            CartManager.clear()
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        btnAll.setOnClickListener { adapter.updateList(foodList) }
        btnBurgerCategory.setOnClickListener { filterCategory("Burger") }
        btnPizzaCategory.setOnClickListener { filterCategory("Pizza") }
        btnBiryaniCategory.setOnClickListener { filterCategory("Biryani") }
        btnDosaCategory.setOnClickListener { filterCategory("Dosa") }

        etSearch.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val query = s.toString().trim().lowercase()
                val filtered = foodList.filter {
                    it.name.lowercase().contains(query) || it.description.lowercase().contains(query)
                }
                adapter.updateList(filtered)
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }

    override fun onResume() {
        super.onResume()
        updateCartBadge()
    }

    private fun filterCategory(category: String) {
        val filtered = foodList.filter { it.name.equals(category, ignoreCase = true) }
        adapter.updateList(filtered)
    }

    private fun updateCartBadge() {
        val count = CartManager.cartList.sumOf { it.quantity }
        tvCartBadge.text = "Cart Items: $count"
    }
}