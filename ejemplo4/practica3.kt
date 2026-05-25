/*

 problema3: Un controlador PLC bloquea al acceso tras 3 intentos fallidos de ingresar una clave de seguridad
 */
fun main() {
    // Definimos las claves autorizadas
    val claveAdmin = "PLC_Admin_2026"
    val claveOperador = "OP_Norte_02"
    
    var intentos = 0
    var accesoConcedido = false

    println("SISTEMA DE CONTROL PLC - INGRESE CREDENCIALES")

    do {
        print("Ingrese clave de seguridad: ")
        val entrada = readln()

        // Verificamos si la entrada coincide con alguna de las dos claves
        if (entrada == claveAdmin || entrada == claveOperador) {
            println("\n[ACCESO CONCEDIDO] Bienvenido al controlador.")
            accesoConcedido = true
        } else {
            intentos++
            val restantes = 3 - intentos
            if (restantes > 0) {
                println("Clave incorrecta. Le quedan $restantes intentos.")
            }
        }

    } while (!accesoConcedido && intentos < 3)

    // Lógica de bloqueo tras fallar los intentos
    if (!accesoConcedido) {
        println("\n[ALERTA DE SEGURIDAD]")
        println("SISTEMA BLOQUEADO: Se han agotado los 3 intentos permitidos.")
    }
}