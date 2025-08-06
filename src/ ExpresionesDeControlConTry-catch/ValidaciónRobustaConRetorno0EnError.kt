package ` ExpresionesDeControlConTry-catch`

fun convertirASeguro(texto: String): Int {
    return try {
        texto.toInt()
    } catch (e: NumberFormatException) {
        0
    }
}

fun main() {
    val entrada = "hola"
    val resultado = convertirASeguro(entrada)
    println("Resultado seguro: $resultado")
}
