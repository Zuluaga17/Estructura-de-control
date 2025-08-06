package ExpresionesDeControl

fun main() {
    for (pos in 1..10) {
        println("Avanzando a posición $pos")
        if (pos == 6) {
            println("¡Salida encontrada en la posición $pos!")
            break
        }
    }
}
