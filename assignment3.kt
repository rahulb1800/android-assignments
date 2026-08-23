package com.pes.app1

fun main() {
    val phoneNumbers = listOf<String>("1234567890", "14342", "2382039034", "190382309")

    /*
    1. Using lambda expression, filter out invalid phone numbers [10-digit]
    2. Using lambda, forEach() and map() print all phone numbers. If invalid print "NAN"

     */

    val realNumbers = phoneNumbers.filter { phoneNumber ->
        phoneNumber.length == 10
    }

    println("The real numbers are: $realNumbers")

    phoneNumbers.map { number ->
        if (number.length == 10) {
            println("This is a valid number: $number")
        } else {
            println("NAN")
        }
    }

    phoneNumbers.forEach { number ->
        println(number)
    }


}