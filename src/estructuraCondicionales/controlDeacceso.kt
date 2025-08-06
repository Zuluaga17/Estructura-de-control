package estructuraCondicionales

fun main() {
    print("Ingresa tu edad: ")
    val edad = readLine()?.toIntOrNull() ?: 0

    print("¿Tienes invitación especial? (sí/no): ")
    val invitacion = readLine()?.lowercase() ?: "no"

    val acceso = if (edad >= 18 || invitacion == "sí") "Acceso permitido" else "Acceso denegado"

    println(acceso)
}
