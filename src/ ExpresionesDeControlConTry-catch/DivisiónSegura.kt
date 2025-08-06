package ` ExpresionesDeControlConTry-catch`

fun main() {
    try {
        val resultado = 10 / 0
        println("Resultado: $resultado")
    } catch (e: ArithmeticException) {
        println("Error: División por cero no permitida.")
    }
}
