package com.jeremi.laporkampus.profil

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
