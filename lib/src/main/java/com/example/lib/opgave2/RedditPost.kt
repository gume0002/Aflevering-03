package com.example.lib.opgave2

import java.time.LocalDate

class RedditPost(private var author: String, private var title: String) : Comparable<RedditPost> {

    private val date = LocalDate.now() // LocalDate.now() er fundet med chatGPT
    private var upvotes = 1
    private var downvotes = 1

    fun upVote() {
        upvotes++
    }

    fun downVote() {
        downvotes++
    }

    fun score() = upvotes - downvotes

    override fun toString(): String {

        return "Forfatter: $author - Titel: $title -  Upvotes: $upvotes - Downvotes: $downvotes - Date $date"
    }

    override fun compareTo(other: RedditPost): Int { // Hjælp fra google
        return score().compareTo(other.score())
    }

}
