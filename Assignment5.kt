package com.pes.lib


// TODO - add exception handling
fun getNumber(data: String): Int {
    // String.toInt()
    try{
        println(data.toInt())
        return data.toInt()
        }
    catch (e: NumberFormatException){
        println("Invalid input")
        return -1
    }
}

fun main() {
    getNumber("12") // string with only digits
    getNumber("a1as")
    getNumber("13")
    getNumber("14.33")
}

