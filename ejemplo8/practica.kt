import java.util.Scanner

fun main() {
    val scanner = Scanner(System.`in`)
    val matriz3: Array<IntArray>
    println("--- Llenando la Primera Matriz (3x3) ---")
    val matriz1 = leerMatriz(scanner)
    println("\n--- Llenando la Segunda Matriz (3x3) ---")
    val matriz2 = leerMatriz(scanner)
    matriz3 = sumarMatrices(matriz1, matriz2)
    println("\n--- Matriz Resultante (Suma) ---")
    imprimirMatriz(matriz3)
}

fun leerMatriz(scanner: Scanner): Array<IntArray> {
    val matriz = Array(3) { IntArray(3) }
    for (i in 0 until 3) {
        for (j in 0 until 3) {
            print("Valor para la posición [$i][$j]: ")
            matriz[i][j] = scanner.nextInt()
        }
    }
    return matriz
}

fun sumarMatrices(m1: Array<IntArray>, m2: Array<IntArray>): Array<IntArray> {
    val resultado = Array(3) { IntArray(3) }
    for (i in 0 until 3) {
        for (j in 0 until 3) {
            resultado[i][j] = m1[i][j] + m2[i][j]
        }
    }
    return resultado
}

fun imprimirMatriz(matriz: Array<IntArray>) {
    for (i in 0 until 3) {
        println(matriz[i].joinToString(", "))
    }
}