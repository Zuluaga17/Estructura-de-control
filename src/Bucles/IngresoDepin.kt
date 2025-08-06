package Bucles

fun main() {
    val pinCorrecto = "1234"
    var intentos = 0
    var pinIngresado: String

    do {
        print("Ingresa tu PIN: ")
        pinIngresado = readLine() ?: ""
        intentos++
        if (pinIngresado == pinCorrecto) {
            println("PIN correcto")
            break
        } else {
            println("PIN incorrecto")
        }
    } while (intentos < 3)

    if (intentos == 3 && pinIngresado != pinCorrecto) {
        println("Intentos agotados")
    }
}
