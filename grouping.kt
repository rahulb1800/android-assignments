package com.pes.app1

/*

TYPES OF GROUPINGS:

Groupings are by default immutable
1. Array - Collection of fixed no. of elements
2. List - Dynamic arrays, size of array can be changed
3. Set - Unique elements, no other elements can have same value
4. Map - Key-Value pairs, keys act as index
*/

fun main(){
    val nameList = listOf<String>("john","man","dan")
    val nickNames = mutableListOf("John","man","dan")

    val numbers = listOf(11,20,21,22,100,23,34,18)

    val evenList = numbers.filter ({ element->
        element %2 == 0 })

    val oddList = numbers.filter ({ element->
        element %2 != 0 })

    println("Even numbers: $evenList")
    println("Odd numbers: $oddList")

}