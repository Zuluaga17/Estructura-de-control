package estructuraCondicionales

fun main() {
    print("Ingresa un número del 1 al 7: ")
    val dia = readLine()?.toIntOrNull() ?: 0

    val nombreDia = when(dia) {
        1 -> "Lunes"
        2 -> "Martes"
        3 -> "Miércoles"
        4 -> "Jueves"
        5 -> "Viernes"
        6 -> "Sábado"
        7 -> "Domingo"
        else -> "Número inválido"
    }

    println(nombreDia)
}
