package com.pes.lib

fun main() {

    val data = "Hi! How are you?"

    // 1. how many vowels in the string
    var vowel = 0
    for (char in data) {
        if (char.lowercase() in "aeiou") {
            vowel++
        }
    }

    // 2. how many spaces
    var space = 0
    for (char in data) {
        if (char == ' ') {
            space++
        }
    }
    // use of 'when' as a expression
    val description = when {
        vowel > space -> "more vowels than spaces"
        vowel < space -> "more spaces than vowels"
        else -> " equal vowels and spaces"
    }

    println("String: $data")
    println("Vowel count: $vowel")
    println("Space count: $space")
    println(description)
}