package ` ExpresionesDeControlConTry-catch`

fun main() {
    val texto = "abc"
    try {
        val numero = texto.toInt()
        println("Número: $numero")
    } catch (e: NumberFormatException) {
        println("Error: No se puede convertir a número.")
    }
}
