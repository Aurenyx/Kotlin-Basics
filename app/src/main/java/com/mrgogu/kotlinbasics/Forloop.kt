package com.mrgogu.basics

//fun main(){
//
//    val fruitlist=mutableListOf("Mango","Orange", "Apple", "Watermelon","DragonFruit")
//
////    for (item in fruitlist){
//////
////        if(item=="Apple"){
//////            break
////            continue
////        }
////        println(item)
////    }
//
//    /*   for (index in 0 until fruitlist.size)  OR */ for (index in 0..4){
//
//        println("The ${fruitlist[index]} is at index $index")
//    }
//}


fun main() {
    val num = mutableListOf(1, 2, 3, 4, 5)

    for (index in 0 until num.size){

        num[index]=num[index]*2

    }
    println(num)

}




