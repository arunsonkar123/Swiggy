package com.example.swiggycloneapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class FoodAdapter(
    private var list: List<FoodItem>,
    private val onItemAdded: () -> Unit
) : RecyclerView.Adapter<FoodAdapter.VH>() {

    class VH(view: View) : RecyclerView.ViewHolder(view) {
        val imgFood: ImageView = view.findViewById(R.id.imgFood)
        val tvFoodName: TextView = view.findViewById(R.id.tvFoodName)
        val tvFoodDescription: TextView = view.findViewById(R.id.tvFoodDescription)
        val tvFoodPrice: TextView = view.findViewById(R.id.tvFoodPrice)
        val btnAdd: Button = view.findViewById(R.id.btnAdd)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_food, parent, false)
        return VH(view)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = list[position]

        holder.imgFood.setImageResource(item.image)
        holder.tvFoodName.text = item.name
        holder.tvFoodDescription.text = item.description
        holder.tvFoodPrice.text = "₹${item.price}"

        holder.btnAdd.setOnClickListener {
            CartManager.addItem(item)
            Toast.makeText(holder.itemView.context, "${item.name} added to cart", Toast.LENGTH_SHORT).show()
            onItemAdded()
        }
    }

    override fun getItemCount(): Int = list.size

    fun updateList(newList: List<FoodItem>) {
        list = newList
        notifyDataSetChanged()
    }
}