//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    //println("Hola mundo!")
    // Esta funcion sirve para imprimir texto en consola

    /*
    println("Hola mundo!")
    println("Hola mundo!")
    println("Hola mundo!")
     */

    // *** VARIABLES ***
    // val -> valor que no cambia = inmutable o constante ej. PI
    // var -> valor que puede cambiar = mutable
    // val nombre = "Marcelo"
    // var edad = 27

    //println(nombre)
    //println(edad)

    //edad = 26
    //println(edad)


    // *** TIPOS DE DATOS BASICOS ***

    // Int      -> numeros enteros
    // Double   -> numeros decimales
    // String   -> texto
    // Boolean  -> verdadero/falso
    // Char     -> un solo caracter

    //val edad: Int = 27
    //val precio: Double = 19.5
    //val nombre: String = "Marcelo"
    //val activo: Boolean = true
    //val caracterInicial: Char = 'R'

    // *** INTERPOLACION DE STRINGS ***

    //val nombre: String = "Gerardo"
    //val edad: Int = 30

    //println("Hola, mi nombre es $nombre y tengo $edad años ")

//    val precio: Int = 100
//    val descuento: Int = 20

    //println("Precio final es de ${precio - descuento}")

    // *** OPERADORES ARITMETICOS ***

    // + -> suma
    // - -> resta
    // * -> multiplicacion
    // / -> division
    // % -> modulo

//    val a = 10
//    val b = 3
//
//    println(a + b)
//    println(a - b)
//    println(a * b)
//    println(a / b)
//    println(a % b)

    // *** OPERADORES DE COMPARACION ***

    // >    -> mayor que
    // <    -> menor que
    // >=   -> mayor o igual que
    // <=   -> menor o igual que
    // ==   -> igual
    // !=   -> diferente de

//    val edad = 18
//    println(edad > 18)
//    println(edad < 18)
//    println(edad >= 18)
//    println(edad <= 18)
//    println(edad == 18)
//    println(edad != 18)

    // *** OPERADORES LOGICOS ***

    // && -> Y lógico
    // || -> O lógico
    // !  -> negación

//    val tieneEntrada: Boolean = true
//    val esMayorDeEdad: Boolean = false
//
//    println(tieneEntrada && esMayorDeEdad)
//    println(tieneEntrada || esMayorDeEdad)
//    println(!tieneEntrada)

    // *** LEER DATOS DE LA CONSOLA ***

//    print("Ingresa un nombre: ")
//    val nombre = readln()
//
//    print("Ingresa tu edad: ")
//    val edad: Int = readln().toInt()
//
//    println("Hola, mi nombre es $nombre, y tengo ${edad + 5} años")

    // *** TAREA CLASE 3 ***

//    print("Por favor, indica tu nombre y apellido: ")
//    val nombre: String = readln();
//
//    print("Ahora, introduce tu edad: ")
//    val edad: Int = readln().toInt()
//
//    print("Finalmente, escribe de que ciudad eres: ")
//    val ciudad: String = readln()
//
//    println("Hola, mi nombre es $nombre, tengo $edad años y soy de la ciudad de $ciudad")
//
//    print("Introduce el primer número: ")
//    val numero1: Double = readln().toDouble()
//
//    print("Introduce el segundo número: ")
//    val numero2: Double = readln().toDouble()
//
//    println("\nResultados:")
//
//    println("Suma: ${numero1 + numero2}")
//    println("Resta: ${numero1 - numero2}")
//    println("Multiplicación: ${numero1 * numero2}")
//
//    if (numero2 != 0.0) {
//        println("División: ${numero1 / numero2}")
//    } else {
//        println("División: No se puede dividir entre cero")
//    }
//
//    println("Módulo: ${numero1 % numero2}")



//    val edad: Int = 18
//
//    if (edad >= 18){
//        println("Eres mayor de edad")
//    } else {
//        println("Eres menor de edad")
//    }




    // *** TAREA CLASE 4 ***

    // Ejercicio 1 - Enunciado: Pedir la edad de una persona e indicar si es mayor de edad.
    print("Indícanos tu edad: ")
    val edad: Int = readln().toInt()
    if (edad >= 18){
        println("Eres mayor de edad")
    } else {
        println("No eres mayor de edad")
    }

    // Ejercicio 2 - Enunciado: Pedir un número e imprimir su tabla de multiplicar del 1 al 10.
    print("Danos un número: ")
    val numero: Int = readln().toInt()
    for (index in 1..10){
        println("Múltiplo de $numero por $index: ${numero * index}")
    }

    // Ejercicio 3 - Enunciado: Crear una función que reciba tres notas y devuelva el promedio.
    print("Escribe la primer nota: ")
    val n1: Double = readln().toDouble()
    print("Escribe la segunda nota: ")
    val n2: Double = readln().toDouble()
    print("Escribe la tercer nota: ")
    val n3: Double = readln().toDouble()

    val promedio = promediar(n1, n2, n3)
    println("El promedio es: $promedio")
}

fun promediar(n1: Double, n2: Double, n3: Double): Double{
    return (n1 + n2 + n3) / 3
}