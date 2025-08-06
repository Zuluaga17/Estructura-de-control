package estructuraCondicionales

fun main() {
    print("Ingresa la extensión del archivo (sin punto): ")
    val ext = readLine()?.lowercase() ?: ""

    val tipo = when(ext) {
        "jpg", "png" -> "Imagen"
        "pdf" -> "Documento"
        "txt" -> "Texto plano"
        else -> "Tipo desconocido"
    }

    println(tipo)
}
