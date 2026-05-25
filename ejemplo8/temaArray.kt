/*
----tipo------Arreglo----
int           IntArray
Double        DoubleArray
Float         FloatArray
Boolean       BooleanArray  

 */
 fun main(){
    //numeros
    val numeros = arrayOf(1,2,3,4,5)
    println()
    val nombres = arrayOf("Ana", "Luis","Carlos")
    println(nombres[1])

    //Recorrer arreglos
    val frutas =  arrayOf("Manzana", "Pera","Uva")
    for (fruta in frutas){
        println(fruta)

    }
    //Arreglo vacio
    val num = Array(5) { 0 }
    //Matriz
    val matriz = arrayOf(
        arrayOf(1,2),
        arrayOf(3,4)
    )
    println(matriz[1][0])
 }
 /*
 suma de dos matrices 3x3 en kotlin
 Crear un progrma que permita al usuario ingresar por el teclado los valores de dos matrices de tamaño 3x3 y posteriormente la suma de
 ambas matrices, mostrando el resultado en pantalla

 -----Explicacion del programa---
 se crean tres matrices
    matriz1 para almacenar la primera matriz
    matriz2 para almacenar la primera matriz
    resultado para la suma de las matrices

  */