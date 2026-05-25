fun main(parametro: Array<String>){
    print("Ingrese cordenada x del punto":)
    val x = readln().toInt()
    print("Ingrese coordenada y del punto:  ")
    val y = readln().toInt()

    when{
        x > 0 && y > 0 -> print("Primer cuadrante")
        x < 0 && y > 0 -> print("segundo cuadrante")
        x < 0 && y < 0 -> print("Tercer cuadrante")
        x > 0 && y < 0 -> print("Cuarto cuadrante")
        else -> println("El punto se encuentra en un eje")
    }

}










