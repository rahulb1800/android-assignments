package com.pes.app1

/* class student(var name:String, val rollno: Int = 1) {

    var marks: Int
    var age: Int = 15
    companion object{
        //access property and methods without an instance
        var count = 0
    }

    init {
        marks = 0
        println("Init executed")
        count++
    }


    fun displayStud() {
        println("Student name: $name")
        println("Student rollno: $rollno")
        println("Student marks: $marks")
        println("Student age: $age")
    }

    constructor(stdName: String, rollno: Int, marks: Int) : this(stdName, rollno) {
        this.marks = marks
        println("Constructor executed")
    }

    constructor(stdName: String, rollno: Int, marks: Int, age: Int) : this(stdName, rollno, marks) {
        this.age = age
        println("Constructor executed")
    }

}


//employee

var name: String = ""
var id: Int = 0
var salary: Int = 100

fun printInfo(){
    println("Employee name: $name")
    println("Employee id: $id")
    println("Employee salary: $salary")
}

class employee(name: String, id: Int, income: Int){
    var name: String = name
    var id: Int = id
    var salary: Int = income

    fun printInfo(){
        println("Employee name: $name")
        println("Employee id: $id")
        println("Employee salary: $salary")
    }
}
class developer(name: String, id: Int, salary: Int) : employee(name, id, salary){
    override fun printInfo(){
        super.printInfo()
        println("Developer name: $name")
        println("Developer id: $id")
        println("Developer salary: $salary")
    }
}


fun main(){
    var std1 = student("John",1,43)
    std1.displayStud()

    var std2 = student("Pater",1,54)
    std2.displayStud()

    var std3 = student("Jim",1,56)
    std3.displayStud()

    println("Total students: ${student.count}")

    //employee data
    var dev1 = employee("John",1,43)
    dev1.printInfo()

    var dev2 = developer("Pater",1,54)
    dev2.printInfo()

    var dev3 = developer("Jim",1,56)
    dev3.printInfo()
}

*/