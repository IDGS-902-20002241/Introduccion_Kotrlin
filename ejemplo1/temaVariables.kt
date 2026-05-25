fun main() {
    val saludar = "Hola" //inmutable
    val nombre: String = "kotlin" //mutable
    println("$saludar $nombre")
    println("Ingresa primer número")
    val num1= readln().toInt()
    println("Ingresa segundo número")
    val num2= readln().toInt()
    val res= num1+num2
    println("La suma es: $res")
}