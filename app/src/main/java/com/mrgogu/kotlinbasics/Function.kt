package com.mrgogu.basics

fun main() {
//    val myBook= BookClass()
//    val book= BookClass("The Power of Subconscious Mind","Joseph Morphy",2001)
//
//    println(book.author)
//    println(book.title)
//    println(book.yearpublished)




    var rocky= Dog("Rocky", "Rottweiler", 2)
//    println(rocky.bread)
//    println(rocky.name)
    println("${rocky.name} is a ${rocky.bread} and ${rocky.age} years old")
    rocky.age=12
    println("Ten years has been passed!!")
    println("Now Rocky is 12 years old")



}

//    println("Enter two Int numbers:")
//    val num1= readln()
//    val numn= num1.toInt()
//    val num2= readln()
//    val numm=num2.toInt()
//    var myresult= add(numn,numm)
//    val myans= divide(numn,numm)
//    println("The result is $myans")
//}
//fun divide(num1: Int,num2: Int): Double{
//    val ans=num1/num2.toDouble()
//    return ans
//}
//fun add(num1: Int, num2: Int): Int{
//    val result=num1+num2
//    println("The result is $result ")
//    return result
//}