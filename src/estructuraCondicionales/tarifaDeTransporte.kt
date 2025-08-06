package estructuraCondicionales

fun main() {
    print("Ingresa tu edad: ")
    val edad = readLine()?.toIntOrNull() ?: 0

    when {
        edad < 12 -> println("Tarifa infantil")
        edad in 12..64 -> println("Tarifa general")
        else -> println("Tarifa de adulto mayor")
    }
}
