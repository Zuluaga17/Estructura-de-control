package ` ExpresionesDeControlConTry-catch`

fun main() {
    val entrada = "10"
    var numero: Int

    try {
        numero = entrada.toInt()
        try {
            val resultado = 100 / numero
            println("Resultado: $resultado")
        } catch (e: ArithmeticException) {
            println("Error: División por cero.")
        }
    } catch (e: NumberFormatException) {
        println("Error: Entrada no válida.")
    }
}
