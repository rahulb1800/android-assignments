package com.pes.app1

import android.R

fun add(a: Int, b: Int) : Int {
    println("Doing addition")
    return a + b
}

//function overloading
fun add(a: Double, b: Double) : Double {
    println("Doing addition")
    return a + b
}

fun add(a: String, b: String) : String = a + ' ' + b

fun joinStrs(vararg strs: String){
    var joined: String = ""
    for (str in strs){
        joined += str + " "
    }
    println(joined)
}

fun processData(data: String?){
    if (data != null){
        println(data.length)
    }

    //Safe call operator, another way to do it
    println("Length: ${data?.length}")

    //Elvis Operator
    val len = data?.length ?:0

}

fun main() {

    convert(names = arrayOf( "john", null, "peter", "mary"))
}

//HOMEWORK
fun convert(names: Array<String?>){

    //convert name in array into uppercase
    //use exploit null check, safe call operator elvis operator, and assertion operator

    
    //null check
    for (name in names) {
        if (name != null) {
            println(name.uppercase())
        } else {
            println("NULL")
        }
    }

    println("\n")
    //safe call operator
    for (name in names) {
        println(name?.uppercase())
    }

    println("\n")
    //elvis operator
    for (name in names) {
        println(name?.uppercase() ?: "NULL")
    }

    println("\n")
    //assertion operator
    for (name in names) {
        if (name != null){
            println(name!!.uppercase())
        }
        else{
            println("NULL")
        }
    }

}
