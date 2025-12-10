package com.mrgogu.basics

class BookClass(val title: String="Unknown", val author: String="Anonymous", val yearpublished: Int =2025) {
    init {
        mybook(title,author,yearpublished)
        custombook(title,author,yearpublished)
    }
    fun mybook(title: String,author: String,yearpublished: Int){
        println("The Book $title published at year $yearpublished written by $author")
    }
    fun custombook(title: String,author: String,yearpublished: Int){
        println("The Book $title published at year $yearpublished written by $author")
    }

}