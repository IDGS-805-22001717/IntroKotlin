/*
suma de dos matrices 3x3 en kotlin

Crea un programa que permita al usuario ingresar por teclado los valores
de dos matrices de tamaño 3x3 y posteriormente realizar la suma de ambas:
mostrando el resultado en pantalla

Explicacion del programa
Se crea tres funciones
    °Matriz para almacenar la primera matriz
    °Matriz para almacenar la segunda matriz
    °Resultado para guardar la suma

  
 */

 fun main() {

    val matriz1 = Array(3) { IntArray(3) }
    val matriz2 = Array(3) { IntArray(3) }
    val resultado = Array(3) { IntArray(3) }

    ingresarMatriz(matriz1, "Matriz 1")
    ingresarMatriz(matriz2, "Matriz 2")
    sumarMatrices(matriz1, matriz2, resultado)

    println("\n Resultado de las sumas")
    mostrarMatriz(resultado)
}



fun ingresarMatriz(matriz: Array<IntArray>, nombre: String) {
    println("\n Datos de $nombre")
    for (i in 0..2) {
        for (j in 0..2) {
            print("Ingrese valor $i, $j: ")
            matriz[i][j] = readLine()!!.toInt()
        }
    }
}


fun sumarMatrices(
    matriz1: Array<IntArray>,
    matriz2: Array<IntArray>,
    resultado: Array<IntArray>
) {

    for (i in 0..2) {
        for (j in 0..2) {
            resultado[i][j] = matriz1[i][j] + matriz2[i][j]
        }
    }
}


fun mostrarMatriz(matriz: Array<IntArray>) {
    for (i in 0..2) {
        for (j in 0..2) {
            print("${matriz[i][j]} ")
        }
        println()
    }
}