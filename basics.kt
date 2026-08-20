@file:Suppress("CAST_NEVER_SUCCEEDS")

package com.pes.app1

fun main(){
    whenExpression()
}

fun basics(){
    var name = "pes"
    val studentCount: Short = 720
    println(name.uppercase())

    println("This $name has like some $studentCount people")

    name = "Hello how are you"

    println("No of chars: ${name.length} ")
    println("First char: ${name[0]} ")
    println("Last char: ${name.last()} ")
    println("Is Question: ${name.last()=='?'} ")

}

//arrays
fun array(){
    val numbers = arrayOf(3,2,5,4,8)
    println("nos ${numbers.contentToString()}")

    println(numbers.size)
    println(numbers.first())
    println(numbers.last())
    println(numbers[1])


    //non-nullable
    var x = 10

    //nullable
    var y: Int = 10
    if (y !=null)
        y.toLong()
        }

fun condition(){
    val x = 100
    val y = 20
    if(x>y){
        println("$x is max")
    }
    else{
        println("$y is max")
    }

    var max = if (x>y) x else y
    println(max)
}

fun null_data(){

    var data = "9"
    val intData = data as? Int
    println("Converted Integer: $intData")
}

fun when_switches(){
    val marks = 76
    when(marks){
        100 -> println("okay")
        in 75..100 -> println("nice")
        in 0..75 -> println("You're expelled")
    }

    val grade: String = when(marks){
        100 -> "B"
        in 75..100 -> "A"
        in 43..75 -> "A++"
        in 0..43->"F"
        else -> "fail"
    }
    println(grade)
}

fun iterate(){
    val data = arrayOf(1,2,3,4,5)
    for (num in data){
        println(num)
    }
}

fun string(){
    val str = "hello"
    var count = 0

    for (ch in str){
        if (ch == 'l')
            count += 1

        println("$ch")
    }
    println("No of L's: $count")

}

fun whenExpression(){
    //use of 'when' as an expression
    var data = "Hello man! Oolong tea are we doing today"
    var vowelCount = 0
    var spaceCount = 0

    for (ch in data.lowercase()) {
        vowelCount += when (ch) {
            'a', 'e', 'i', 'o', 'u' -> 1
            else -> 0
        }

        spaceCount += when (ch) {
            ' ' -> 1
            else -> 0
        }
    }
    println(vowelCount)
    println(spaceCount)
}