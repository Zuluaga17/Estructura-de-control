package estructuraCondicionales

fun main() {
    print("Ingresa la temperatura en °C: ")
    val temp = readLine()?.toIntOrNull() ?: Int.MIN_VALUE

    val estado = when {
        temp < 0 -> "Bajo cero"
        temp in 0..14 -> "Fría"
        temp in 15..25 -> "Agradable"
        else -> "Calurosa"
    }

    println(estado)
}
