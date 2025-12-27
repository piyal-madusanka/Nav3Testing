package com.madushanka.nav3

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform