import kotlin.math.pow

fun mostrarMayor(v1: Int, v2: Int,v3: Int){
        println("Mayor")
        if(v1 > v2 && v1 > v3)
            println(v1)
        else
            if(v2 > v3)
                println(v2)
            else
                println(v3)
}
fun limpiarPantalla(){      
    ProcessBuilder("cmd", "/c", "cls")
    .inheritIO()
    .start()
    .waitFor()

}
fun main(){
    limpiarPantalla()
    println("Ingrese primer valor: ")
    val valor1 = readln().toInt()
    println("Ingrese segundo  valor: ")
    val valor2 = readln().toInt()
    println("Ingrese tercer valor: ")
    val valor3 = readln().toInt()
    //limitar número de decimales
    println(String.format("%2.f", 3.141698))

    mostrarMayor(valor1,valor2,valor3)

}
