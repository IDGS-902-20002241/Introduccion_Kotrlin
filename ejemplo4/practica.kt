/*
Problema 1:un prgrama solicita al usuario ingresar el diametro de una tuberia.
No se permiten valores negativos o 0. el programa debe pedir  el dato repetidamente
hasta que el usuario ingrese un valor valido


*/
fun main(){
   
    //do- .while
    var cant = 0
    var suma = 0
    var valor : Int
    do{
        print("Ingresa un valor del diametro de la tuberia (no usar ni 0 ni números negativos)")
        valor = readln().toInt()
       
    }while(valor == 0 || valor < 0)
    if (valor != 0 && valor > 0){
       
        print("valor de diametro $valor valido")
    }else
        println("El valor ingresado no es valido")
}
