/*
Un programa solicita al usuario ingresar el diametro de una tuberia.
No se permiten valores negativos o cero. El programa debe pedir el dato repetidamente
hasta que el usuario ingrese un valor válido.
 */

fun main() {
    var valor: Double = 0.0

    do {
        println("Ingrese el diametro de la tuberia:")
        valor = readln().toDouble()
        
        if (valor <= 0) {
            println("El valor debe ser mayor a 0")
        }
    } while (valor <= 0)

    println("El diametro es: $valor")
}
