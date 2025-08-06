package ExpresionesDeControl

fun main() {
    loop@ for (i in 0..5) {
        for (j in 0..5) {
            if (i + j == 5) {
                println("Corte en i=$i y j=$j (suma=5)")
                break@loop
            }
        }
    }
}
