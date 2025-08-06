package ` ExpresionesDeControlConTry-catch`

import java.io.File
import java.io.FileNotFoundException

fun main() {
    try {
        val contenido = File("archivo.txt").readText()
        println(contenido)
    } catch (e: FileNotFoundException) {
        println("Error: El archivo no existe.")
    }
}
