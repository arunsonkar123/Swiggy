package com.example.swiggycloneapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CartAdapter(
    private val cartList: MutableList<CartItem>,
    private val onCartUpdated: () -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvCartName: TextView = itemView.findViewById(R.id.tvCartName)
        val tvCartPrice: TextView = itemView.findViewById(R.id.tvCartPrice)
        val tvQuantity: TextView = itemView.findViewById(R.id.tvQuantity)
        val btnPlus: Button = itemView.findViewById(R.id.btnPlus)
        val btnMinus: Button = itemView.findViewById(R.id.btnMinus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val item = cartList[position]

        holder.tvCartName.text = item.food.name
        holder.tvCartPrice.text = "₹${item.food.price * item.quantity}"
        holder.tvQuantity.text = item.quantity.toString()

        holder.btnPlus.setOnClickListener {
            CartManager.increaseQuantity(position)
            notifyDataSetChanged()
            onCartUpdated()
        }

        holder.btnMinus.setOnClickListener {
            CartManager.decreaseQuantity(position)
            notifyDataSetChanged()
            onCartUpdated()
        }
    }

    override fun getItemCount(): Int = cartList.size
}