package com.example.mobdevact1

fun main() {
    val numbers = listOf(11, 35, 3, 69, 50)
    var max = numbers[0]

    for (num in numbers) {
        if (num > max) {
            max = num
        }
    }

    println("The largest number is $max")
}