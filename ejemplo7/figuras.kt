/*
    Crear un programa que permita calcular el area de 4 figuras utilizando funciones
    para cada figura, mostrara un menu para elegir la figura a calcular el area, pedira
    los valores necesarios y mostrar el resultado, a continuacion, mostrara nuevamente 
    el menu a elegir 
 */

 import kotlin.math.pow

 fun main(){
    limpiarPantalla()
    var opcion: Int
    do {
        print("Selecciona una opcion: ")
        println("1:Cuadrado")
        println("2:Rectangulo")
        println("3:Triangulo")
        println("4:Rombo")
        println("5:Salir")
        
        
        opcion = readln().toInt()

        when (opcion) {
            1 -> {
                print("Ingresa el lado del cuadrado: ")
                val lado = readln().toDouble()
                println("El área del cuadrado es: ${areaCuadrado(lado)}")
            }
            2 -> {
                print("Ingresa la base: ")
                val b = readln().toDouble()
                print("Ingresa la altura: ")
                val a = readln().toDouble()
                println("El área del rectangulo es: ${areaRectangulo(b, a)}")
            }
            3 -> {
                print("Ingresa la base: ")
                val b = readln().toDouble()
                print("Ingresa la altura: ")
                val a = readln().toDouble()
                println("El área del triángulo es: ${areaTriangulo(b, a)}")
            }
            4 -> {
                print("Ingresa la diagonal mayor: ")
                val dMayor = readln().toDouble()
                print("Ingresa la diagonal menor: ")
                val dMenor = readln().toDouble()
                println("Resultado: ${areaRombo(dMayor, dMenor)}")
            }
            5 -> println("Fin")
            else -> println("Opción no válida, intenta de nuevo.")
        }
    } while (opcion != 5)

}

fun limpiarPantalla(){
    ProcessBuilder("cmd", "/c", "cls")
        .inheritIO()
        .start()
        .waitFor()
}

fun areaCuadrado(lado: Double): Double = lado * lado

fun areaRectangulo(base: Double, altura: Double): Double = base * altura

fun areaTriangulo(base: Double, altura: Double): Double = (base * altura) / 2

fun areaRombo(dMayor: Double, dMenor: Double) = (dMayor * dMenor) / 2