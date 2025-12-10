package com.mrgogu.kotlinbasics

fun main(){
    println("Enter your age: ")
    val Myage = readln().toInt() // it will only accept an integer value

//    if(Myage>=18){
//    println("can vote")
//    }
//    else{
//        println("can not vote")
//    }

//    if(18<=Myage && Myage<=40){
//        println("YOU can go to club")
//    }
//    else{
//        println("Sorry only younger people are allowed")
//    }

//    if(Myage>=40){
//        println("Please goto home, only youngster are allowed")
//    }
//    else if(Myage>=18){
//        println("you can goto club")
//    }
//    else{
//        println("you are too younger")
//    }

    //OR

        if(Myage in 18..39) // same works as this Myage>=18 && Myage< 40
        {
         println("you can go to club")
    }
    else if(Myage>=40){
            println("Please goto home, only youngster are allowed")
    }
    else{
        println("you are too younger")
    }

}