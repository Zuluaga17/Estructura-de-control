package estructuraCondicionales

fun main() {
    print("Ingresa un carácter: ")
    val input = readLine()
    val c = input?.getOrNull(0) ?: ' '

    val tipo = when {
        c.lowercaseChar() in listOf('a','e','i','o','u') -> "Vocal"
        c.isLetter() -> "Consonante"
        c.isDigit() -> "Número"
        else -> "Símbolo especial"
    }

    println(tipo)
}
