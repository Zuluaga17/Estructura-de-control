package estructuraCondicionales

fun main() {
    print("Ingresa la nota: ")
    val nota = readLine()?.toIntOrNull() ?: 0

    when {
        nota >= 90 -> println("Excelente")
        nota in 70..89 -> println("Bueno")
        nota in 50..69 -> println("Regular")
        else -> println("Reprobado")
    }
}
