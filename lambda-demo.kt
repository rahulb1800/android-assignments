package com.pes.app1

fun main(){
    val data = "PESU"
    var vowelCount = 0

    data.forEach( {ch ->
        if (ch in "aeiou"){
            println(ch)
            vowelCount++
        }
    })

    var spaceCount = 0
    data.forEach ({ ch ->
        if (ch == ' '){
            spaceCount++
        }
    })

    println("Vowel Count: $vowelCount")
    println("Space Count: $spaceCount")

    data.forEach { print(it.uppercase()) }

}