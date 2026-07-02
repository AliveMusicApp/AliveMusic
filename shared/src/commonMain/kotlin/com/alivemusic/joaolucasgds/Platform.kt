package com.alivemusic.joaolucasgds

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform