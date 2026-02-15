package com.example.lib.opgave1

// Opgave 1
open class Article (
    var author: String,
    var title: String
){


    override fun toString(): String {
        return "Forfatter: $author - Titel: $title"
    }

}