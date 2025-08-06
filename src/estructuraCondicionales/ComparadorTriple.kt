package estructuraCondicionales

fun main() {
    print("Ingresa el primer número: ")
    val n1 = readLine()?.toIntOrNull() ?: 0
    print("Ingresa el segundo número: ")
    val n2 = readLine()?.toIntOrNull() ?: 0
    print("Ingresa el tercer número: ")
    val n3 = readLine()?.toIntOrNull() ?: 0

    val mayor = maxOf(n1, n2, n3)
    val menor = minOf(n1, n2, n3)

    val repetidos = when {
        n1 == n2 && n2 == n3 -> "Todos son iguales"
        n1 == n2 || n2 == n3 || n1 == n3 -> "Algunos números se repiten"
        else -> "No hay números repetidos"
    }

    println("Mayor: $mayor")
    println("Menor: $menor")
    println(repetidos)
}
