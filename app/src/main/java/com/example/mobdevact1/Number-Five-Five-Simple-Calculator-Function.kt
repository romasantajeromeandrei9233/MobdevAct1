package com.example.mobdevact1

fun calculator(a: Int, b: Int, op: Char): Int {
    return when (op) {
        '+' -> a + b
        '-' -> a - b
        '*' -> a * b
        '/' -> a / b
        else -> 0
    }
}

fun main() {
    println("5 + 3 = ${calculator(5, 3, '+')}")
    println("10 - 4 = ${calculator(10, 4, '-')}")
    println("6 * 2 = ${calculator(6, 2, '*')}")
    println("20 / 5 = ${calculator(20, 5, '/')}")
}