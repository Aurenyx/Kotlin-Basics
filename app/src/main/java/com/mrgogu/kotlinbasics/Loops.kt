package com.mrgogu.kotlinbasics

fun main(){
//    var count= readln().toInt()
//    while (count <10){
//        println("count is $count")
//       break
//        count = readln().toInt()
//    }
//    println("Loop is terminated")
    println("Enter a number")
    var user = readln()
    while (user <="10"){
        println("User input is $user")
        user = readln()
    }
    println("Terminated")
}