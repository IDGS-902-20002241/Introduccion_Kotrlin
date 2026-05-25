/*
problema2: una bateria comienza  con \(0\%\) de carga. Un cargador añade \(15\%\)\ cada minuto. Se debe detener el ciclo cuando la carga llegue
 o supere el \(100\%\)\.

 */
fun main() {
    var carga = 0
    var minutos = 0

    println("--- Iniciando proceso de carga ---")

    while (carga < 100) {
        println("Minuto $minutos: Nivel de batería al $carga%")
        
        // El cargador añade 15% cada minuto
        carga += 15
        minutos++
    }

    // Resultado final cuando sale del ciclo
    println("--- Carga finalizada ---")
    println("Nivel final: $carga% (Tiempo total: ${minutos} min)")
}
