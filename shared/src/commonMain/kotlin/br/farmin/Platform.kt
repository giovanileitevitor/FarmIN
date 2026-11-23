package br.farmin

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform