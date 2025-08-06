package ` ExpresionesDeControlConTry-catch`

fun main() {
    val texto = "abc"
    val divisor = 0

    try {
        val numero = texto.toInt()
        val resultado = numero / divisor
        println("Resultado: $resultado")
    } catch (e: Exception) {
        when (e) {
            is NumberFormatException -> println("Error: No es un número válido.")
            is ArithmeticException -> println("Error: División por cero.")
            else -> println("Error desconocido.")
        }
    }
}
