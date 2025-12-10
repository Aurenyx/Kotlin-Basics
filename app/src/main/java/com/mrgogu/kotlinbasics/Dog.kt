package com.mrgogu.basics

//class Dog {
//    init {
//        bark()
//    }
//    fun bark(){
//        println("Dog barks")
//    }
//}

class Dog(val name: String /*it is a property*/  ,val bread : String, var age: Int=0 /* or can use var*/ ){

    init {
        bark(name)
    }
    fun bark(name: String){
        println("$name wroof wroof")
    }
}