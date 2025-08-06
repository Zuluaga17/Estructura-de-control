package ExpresionesDeControl

fun hayAprobado(calificaciones: List<Int>): Boolean {
    for (nota in calificaciones) {
        if (nota > 60) return true
    }
    return false
}

fun main() {
    val notas = listOf(40, 55, 61)
    println("¿Hay aprobado? ${hayAprobado(notas)}")
}
