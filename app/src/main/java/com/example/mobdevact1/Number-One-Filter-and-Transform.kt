package com.example.mobdevact1

fun main() {
    val numbers = (1..20)
    val evenDoubled = numbers.filter { it % 2 == 0 }.map { it * 2 }
    println(evenDoubled)
}
