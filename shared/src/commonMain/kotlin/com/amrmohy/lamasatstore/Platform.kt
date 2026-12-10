package com.amrmohy.lamasatstore

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
