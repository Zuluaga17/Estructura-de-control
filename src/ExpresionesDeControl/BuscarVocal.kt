package ExpresionesDeControl

fun indicePrimeraVocal(texto: String): Int? {
    val vocales = listOf('a', 'e', 'i', 'o', 'u')
    for ((i, c) in texto.lowercase().withIndex()) {
        if (c in vocales) return i
    }
    return null
}

fun main() {
    val palabra = "Kotlin"
    println("Primera vocal en índice: ${indicePrimeraVocal(palabra)}")
}
