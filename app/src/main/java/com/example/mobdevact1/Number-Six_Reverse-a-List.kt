package com.example.mobdevact1

fun main() {
    val numbers = mutableListOf(1, 2, 3, 4, 5)
    val reversed = mutableListOf<Int>()

    for (i in numbers.size - 1 downTo 0) {
        reversed.add(numbers[i])
    }

    println("Original: $numbers")
    println("Reversed: $reversed")
}