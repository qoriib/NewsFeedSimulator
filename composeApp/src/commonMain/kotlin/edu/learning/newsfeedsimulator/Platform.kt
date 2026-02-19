package edu.learning.newsfeedsimulator

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform