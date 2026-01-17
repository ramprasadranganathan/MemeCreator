package `in`.rramprasad.memecreator

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform