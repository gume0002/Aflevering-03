package com.example.lib

import com.example.lib.opgave1.Article
import com.example.lib.opgave2.RedditPost
import com.example.lib.opgave3.RedditFrontPage
import com.example.lib.opgave4.Fruits
import com.example.lib.opgave5.Inventory
import kotlin.collections.sortedDescending

fun main() {

    // Opgave 1
    val article1 = Article("Sofie", "Fra Java til Kotlin på en weekend")
    val article2 = Article("Noah", "Byg hurtige REST-klienter")
    val article3 = Article("William", "Clean code i mobile projekter")
    val article4 = Article("Clara", "State management gjort simpelt")
    val article5 = Article("Oliver", "Fejlhåndtering uden hovedpine")

    val articles = ArrayList<Article>()

    fun addArticleToArrayList(): ArrayList<Article> {
        articles.addAll(listOf(article1, article2, article3, article4, article5))
        return articles
    }

    addArticleToArrayList()

    for (article in articles) {
        println(article)
    }

    // Opgave 2

    val post1 = RedditPost("CodeViking", "Kotlin tips du burde kende")
    val post2 = RedditPost("CodeManiac", "Kotlin tips du SKAL kende!")

    post1.upVote()
    post1.upVote()
    post2.downVote()


    val posts = listOf(post1, post2)

    val sorted = posts.sortedDescending()

    sorted.forEach { println("Reddit post: " + it) }

    // Opgave 3

    val frontPage = RedditFrontPage()

    frontPage.addPost(RedditPost("Anna", "Kotlin"))
    frontPage.addPost(RedditPost("Bo", "Java"))

    frontPage.deletePost(0)

    println(frontPage.getPosts())


    // Opgave 4

    println(Fruits().map)

    // Opgave 5

    val inv = Inventory()

    inv.addProduct("Hvid Monster", 100)
    inv.addProduct("Blå Monster", 80)
    inv.addProduct("Pink Monster", 50)

    inv.removeProduct("Hvid Monster", 10)

    inv.displayInventory()

}


