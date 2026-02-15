package com.example.lib.opgave4

class Fruits(
    fruits: List<String> = listOf(
        "apple", "banana", "apple", "orange", "banana", "apple",
        "orange", "banana", "apple", "banana", "apple", "orange",
        "banana", "banana", "apple", "orange", "apple", "orange", "banana"
    )
) {
    val map = mutableMapOf<String, Int>()

    init {
        for (fruit in fruits) { // hjælp fra google
            map[fruit] = map.getOrDefault(fruit, 0) + 1
        }

    }

}