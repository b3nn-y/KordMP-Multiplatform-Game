package com.bennysamuel.kordmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform