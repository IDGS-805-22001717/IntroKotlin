/*
--Tipo --  --Arreglo--

Int        IntArray
Double     DoubleArray
Float      FloatArray
Boolean    BooleanArray


 */

 fun main(){
    //Numéros
    val numeros = arrayOf(1,2,3,4,5)
    println(numeros[0])

    //Cadena
    val nombres = arrayOf("Marina","Estrella", "Josue")
    println(nombres[1])

    //Recorrer arreglos
    val frutas = arrayOf("Sandia", "Mango", "Melon")
    
    for(frutas in frutas){
        println(frutas)

        //arreglo vacio
        val numeros = Array(5){0}

        //Matriz
        val matriz = arrayOf(
            arrayOf(1,2),
            arrayOf(3,4)
        )
        println(matriz[1][0])
    }

 }