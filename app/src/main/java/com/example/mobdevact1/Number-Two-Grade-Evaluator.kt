package com.example.mobdevact1

fun main() {
    val grades = listOf(85, 42, 70, 58, 90)

    for (grade in grades) {
        if (grade >= 60) {
            println("$grade = Pass")
        } else {
            println("$grade = Fail")
        }
    }
}