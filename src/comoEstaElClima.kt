import java.util.Scanner

fun main(){
    val scanner = Scanner(System.`in`)
    println("¿como esta el clima de hoy?")
    val weather = scanner.nextInt()

    when(weather) {
        1 -> println("El clima es soleado")
        2 -> println("el clima es nublado")
        3 -> println("el clima es lluvioso")
        4 -> println("el clima es tormentoso")
        5 -> println("el clima es nevado")
        else -> println("preguntale a google")
    }
}