package Bucles

fun main() {
    val numeros = arrayOf(2, 3, 4)
    var producto = 1

    for (num in numeros) {
        producto *= num
    }

    println("Producto: $producto")
}
