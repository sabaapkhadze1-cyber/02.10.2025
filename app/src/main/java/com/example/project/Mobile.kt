package com.example.project

fun main(){
    val p1 = Person("giorgi", id=1)
    p1.name = "nika"
    p1.study(p1.id)


    val s1 = Student("saba", :2, age:20, gpa:3,45)
    s1.study(s1.id)
}

open class Person(val name:String,protected val id:Int):Rame  {
//    val name = ""
//    val id = 0


 open    fun study(a: Int, b: Double): Boolean {
        return false
    }
}
    class student(main:String, id: Int, val gpa:Double):Person(name, id) {
//        val age = 0
        override fun study(a: Int, b: Double): Boolean {
    if(id == 1){
        id++
    }
            return  true
        }
    }

interface Name{
    fun play()
    fun reads():String
}
