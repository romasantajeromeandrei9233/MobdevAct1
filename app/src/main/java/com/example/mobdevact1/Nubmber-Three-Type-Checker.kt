package com.example.mobdevact1

fun main() {
    val mixedList = listOf("Word", 42.23, false, 3)

    for (item in mixedList) {
        when (item) {
            is String -> println("$item is a String")
            is Int -> println("$item is an Int")
            is Boolean -> println("$item is a Boolean")
            is Double -> println("$item is a Double")
            else -> println("$item is an Unknown type")
        }
    }
}