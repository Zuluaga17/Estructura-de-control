package ` ExpresionesDeControlConTry-catch`

fun main() {
    val entrada = "123x"

    val resultado = runCatching { entrada.toInt() }

    resultado
        .onSuccess { println("Número convertido: $it") }
        .onFailure { println("Error al convertir: ${it.message}") }
}
