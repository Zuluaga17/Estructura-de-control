package ExpresionesDeControl

fun main() {
    val numeros = listOf(5, 7, 3, -1, 10)
    var suma = 0

    for (n in numeros) {
        if (n < 0) break
        suma += n
    }

    println("Suma hasta el primer negativo: $suma")
}
