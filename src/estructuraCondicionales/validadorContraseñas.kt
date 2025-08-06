package estructuraCondicionales

fun main() {
    print("Ingresa tu contraseña: ")
    val contraseña = readLine() ?: ""

    when {
        contraseña.length < 6 -> println("Muy débil")
        contraseña.length <= 8 -> println("Débil")
        else -> println("Fuerte")
    }
}
