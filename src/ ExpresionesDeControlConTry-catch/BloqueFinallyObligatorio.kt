package ` ExpresionesDeControlConTry-catch`

fun main() {
    try {
        val resultado = 10 / 2
        println("Resultado: $resultado")
    } catch (e: Exception) {
        println("Error en la operación.")
    } finally {
        println("Operación finalizada")
    }
}
