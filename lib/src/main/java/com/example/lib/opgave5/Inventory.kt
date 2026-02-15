package com.example.lib.opgave5


class Inventory {

    private val inventory = mutableMapOf<String, Int>()

    fun addProduct(name: String, amount: Int) {
        if (amount <= 0) return

        val currentAmount = inventory.getOrDefault(name, 0)
        val newAmount = currentAmount + amount
        inventory[name] = newAmount
    }


    fun removeProduct(name: String, amount: Int) {
        if (amount <= 0) return
        if (!inventory.containsKey(name)) return // Hjælp fra GPT

        val currentAmount = inventory[name]!! // Hjælp fra GPT
        val newAmount = currentAmount - amount

        if (newAmount <= 0){
            inventory.remove(name)
        } else {
            inventory[name] = newAmount
        }
    }

    fun displayInventory() {
        for ((name, amount) in inventory) {
            println("$name: $amount")
        }
    }
}



