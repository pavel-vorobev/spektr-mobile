package io.kiesp.live

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
