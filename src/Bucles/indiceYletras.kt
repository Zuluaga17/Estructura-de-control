package Bucles

fun main() {
    val letras = listOf('A', 'B', 'C')

    for ((indice, letra) in letras.withIndex()) {
        println("Índice $indice: $letra")
    }
}
