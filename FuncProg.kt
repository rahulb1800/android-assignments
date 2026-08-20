package com.pes.app1

//functional programming
fun multiplier(a: Int, b: Int): Int{
    val product = a*b
    println("Multiplier of $a and $b is $product")
    return product
}

fun divide(a: Int, b: Int): Int{
    val result = a/b
    println("Division of $a and $b is $result")
    return result
}

fun doSomething(arg1: Int, arg2: Int, operation: (Int, Int) -> Int){
    val result = operation(arg1, arg2)
    println("Result: $result")
}

fun main(){
    multiplier(350945,754)

    val name: String = "john"
    var mathOp: (Int,Int) -> Int

    mathOp = ::multiplier
    mathOp(2,3)

    mathOp = ::divide
    mathOp(4,2)

}