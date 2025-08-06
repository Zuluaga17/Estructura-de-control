package ExpresionesDeControl

fun main() {
    var suma = 0
    for (i in 1..10) {
        if (i % 3 == 0) continue
        suma += i
    }
    println("Suma sin múltiplos de 3: $suma")
}
