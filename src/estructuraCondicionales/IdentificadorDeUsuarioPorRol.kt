package estructuraCondicionales

fun main() {
    print("Ingresa el rol (admin, moderador, usuario, invitado): ")
    val rol = readLine()?.lowercase() ?: ""

    val permisos = when(rol) {
        "admin" -> "Permisos totales"
        "moderador" -> "Permisos moderados"
        "usuario" -> "Permisos básicos"
        "invitado" -> "Permisos limitados"
        else -> "Rol no reconocido"
    }

    println(permisos)
}
