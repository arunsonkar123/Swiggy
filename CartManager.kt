package com.example.swiggycloneapp

object CartManager {
    val cartList = mutableListOf<CartItem>()

    fun addItem(food: FoodItem) {
        val existingItem = cartList.find { it.food.name == food.name }
        if (existingItem != null) {
            existingItem.quantity++
        } else {
            cartList.add(CartItem(food, 1))
        }
    }

    fun increaseQuantity(position: Int) {
        cartList[position].quantity++
    }

    fun decreaseQuantity(position: Int) {
        if (cartList[position].quantity > 1) {
            cartList[position].quantity--
        } else {
            cartList.removeAt(position)
        }
    }

    fun getTotal(): Int {
        var total = 0
        for (item in cartList) {
            total += item.food.price * item.quantity
        }
        return total
    }

    fun clear() {
        cartList.clear()
    }
}