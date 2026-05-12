/*
Un controlador PLC bloquea el acceso atras 3 intentos fallidos de ingresar una clave de seguridad
 */


fun main() {
    val clave = "clave1234"
    var intentos = 0
    var clave1: String

    do {
        println("Ingrese la clave:")
        clave1 = readln()

        if (clave1 != clave) {
            intentos++
            println("Clave incorrecta. Intentos fallidos: $intentos")
        }

        if (intentos == 3) {
            println("PLC bloqueado. Demasiados intentos fallidos.")
            return
        }

    } while (clave1 != clave)

    println("Acceso concedido")
}

