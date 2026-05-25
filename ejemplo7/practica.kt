/*
Crear un programa que permita calcular el area de 4 figuras,
mostrara un menu para elegir la figura a calcular el area, pedirá los valores necesarios y mostrara el resultado, a continuacion 
mostrara nuevamente el menú termina al elegir opcion 5
 */


fun areaTriangulo(base: Double, altura: Double) {
    val resultado = (base * altura) / 2
    println("El área del triángulo es: ${String.format("%.2f", resultado)}")
}

fun areaCuadrado(lado: Double) {
    val resultado = lado * lado
    println("El área del cuadrado es: ${String.format("%.2f", resultado)}")
}

fun areaCirculo(radio: Double) {
    val resultado = Math.PI * (radio * radio)
    println("El área del círculo es: ${String.format("%.2f", resultado)}")
}

fun areaRectangulo(base: Double, altura: Double) {
    val resultado = base * altura
    println("El área del rectángulo es: ${String.format("%.2f", resultado)}")
}

fun limpiarPantalla() {
    try {
        ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor()
    } catch (e: Exception) {
        // En caso de que no sea Windows o falle
        for (i in 1..50) println()
    }
}

fun main() {
    var opcion: Int
    
    do {
        // limpiarPantalla() // Opcional: descomenta si estás en consola de Windows
        println("\n--- MENÚ DE ÁREAS ---")
        println("1. Triángulo")
        println("2. Cuadrado")
        println("3. Círculo")
        println("4. Rectángulo")
        println("5. Salir")
        print("Elija una opción: ")
        
        opcion = readln().toIntOrNull() ?: 0

        when (opcion) {
            1 -> {
                print("Ingrese la base: ")
                val b = readln().toDoubleOrNull() ?: 0.0
                print("Ingrese la altura: ")
                val h = readln().toDoubleOrNull() ?: 0.0
                areaTriangulo(b, h)
            }
            2 -> {
                print("Ingrese el lado: ")
                val l = readln().toDoubleOrNull() ?: 0.0
                areaCuadrado(l)
            }
            3 -> {
                print("Ingrese el radio: ")
                val r = readln().toDoubleOrNull() ?: 0.0
                areaCirculo(r)
            }   
            4 -> {
                print("Ingrese la base: ")
                val b = readln().toDoubleOrNull() ?: 0.0
                print("Ingrese la altura: ")
                val h = readln().toDoubleOrNull() ?: 0.0
                areaRectangulo(b, h)
            }
            5 -> println("Saliendo del programa...")
            else -> println("Opción no válida, intente de nuevo.")
        }
        
    } while (opcion != 5)
}