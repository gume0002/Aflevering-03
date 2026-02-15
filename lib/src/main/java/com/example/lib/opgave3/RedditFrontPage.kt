package com.example.lib.opgave3

import com.example.lib.opgave2.RedditPost // For at få klassen ind fra min opgave 2

class RedditFrontPage() {
    private val posts = ArrayList<RedditPost>()

    fun addPost(post: RedditPost) {
        posts.add(post)
    }

    fun deletePost(index: Int) {
        if (index in posts.indices) {
            posts.removeAt(index)
        }
    }

    fun getPosts(): List<RedditPost> {
        return posts
    }
}
