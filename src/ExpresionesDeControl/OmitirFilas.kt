package ExpresionesDeControl

fun main() {
    fila@ for (i in 0..3) {
        for (j in 0..3) {
            if (i == j) continue@fila
            println("i=$i, j=$j")
        }
    }
}
