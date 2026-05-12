/*
Una bateria comienza con \(0\%\) de carga. un cargador añade %15 cada minuto
Se debe tener el cliclo cuando la carga llegue o supere el %100
 */


 fun main() {
    var bateria = 0
    var minutos = 0
    
    while (bateria < 100) {
        minutos++
        bateria += 15
        println("Carga: $bateria%")
    }
    
    println("Carga completa en: $minutos min.")
}