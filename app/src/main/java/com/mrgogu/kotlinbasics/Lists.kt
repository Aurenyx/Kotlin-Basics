package com.mrgogu.basics

//fun main(){
//     val immutablelist= listOf("Dog", "Cat","Cow", "Sheep", "Buffalo")
//    val mutableList= mutableListOf("Dog", "Cat","Cow", "Sheep", "Buffalo")
//    println(mutableList[3])
//    mutableList.add("Dragon")
//    println(mutableList)
//    mutableList.add(2,"Bird")
//    println(mutableList)
//    mutableList.remove("Cow")
//    println(mutableList)
//    mutableList.removeAt(4)
//    println(mutableList)
//
//    mutableList[2]="Mango" //Updating on index 2 or replacing Bird by Mango
//    println(mutableList)
//    //or
//    mutableList.set(3,"Tree")
//    println(mutableList) //replace the the element at unit 3(sheep) by Tree
//
//    //Checking the availability of the Element on the string & and returns the string
//    println(mutableList.contains("Cow"))
//    println(mutableList.contains("Mango") )
//}

fun main(){

    val fruitlist=mutableListOf("Mango","Orange", "Apple", "Watermelon","DragonFruit")
//    fruitlist.add("Jackfruit")
//    fruitlist.remove("DragonFruit")
//    println(fruitlist)
//    var available=fruitlist.contains("Apple")
//    if (available){
//        println("Apple is in the list")
//    }
//    else{
//        println("Apple is not present into the list")
//    }
//
//    for (item in fruitlist){
////
//        if(item=="Apple"){
////            break
//            continue
//        }
//        println(item)
//    }

/*   for (index in 0 until fruitlist.size)  OR */ for (index in 0..4){

        println("The ${fruitlist[index]} is at index $index")
    }
}