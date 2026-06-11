//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    // *** CONDICIONALES IF ***
//    val edad: Int = 18
//
//    if (edad >= 18){
//        println("Eres mayor de edad")
//    } else {
//        println("Eres menor de edad")
//    }

//    val edad = 20
//    val mensaje = if (edad >= 18) "Mayor de edad" else "Menor de edad"
//    println(mensaje)

//    val nota = 95
//
//    if (nota >= 90) {
//        println("Excelente!")
//    } else if (nota >= 70) {
//        println("Aprobado!")
//    } else {
//        println("Reprobado!")
//    }

    // *** CONDICIONALES WHEN ***
//    val dia: Int = 3
//
//    val nombreDia = when(dia){
//        1 -> "Lunes"
//        2 -> "Martes"
//        3 -> "Miercoles"
//        4 -> "Jueves"
//        5 -> "Viernes"
//        6 -> "Sabado"
//        7 -> "Domingo"
//        else -> "Dia invalido"
//    }
//    println(nombreDia)

    // *** RANGOS ***
//    val edad = 15
//
//    if (edad in 18..60){
//        println("Eres adulto")
//    } else {
//        println("Eres adolescente")
//    }

    //1..10        -> del 1 al 10
    //1 until 10   -> del 1 al 9
    //10 downTo 1  -> del 10 al 1
    //1..10 step 2 -> 1, 3, 5, 7, 9

    // *** FOR ***

//    for (index in 0..6){
//        println("Numero actual: $index")
//    }

//    val nombres = listOf("Ana", "Luis", "Marta", "Marina")
//
//    for (nombre in nombres){
//        println("Nombre invitado: $nombre")
//    }


    // *** WHILE ***
//    var contador = 1
//
//    while (contador <= 5) {
//        println("Contador: $contador")
//        contador++
//    }

    // *** FUNCIONES ***

    // sin retorno
//    saludar()
//    saludar("Luis")
//    saludar("Marta")
//    saludar("Luis", 28)

    // con retorno
//    val resultadoSumar = sumar(5, 2)
//    print("El resultado es: ${resultadoSumar}")
//    val resultadoMultiplicar = multiplicar(5, 2)
//    println("El resultado es: ${resultadoMultiplicar}")


    // *** LISTAS ***
//    val frutas = listOf("Manzana", "Pera", "Uva")
//
//    println(frutas[2])
//    println(frutas.size)

    // RETO
    //for, while
    //Resultado esperado
    //Fruta 1: Manzana
    //Fruta 2: Pera
    //Fruta 3: Uva

//    for (nombre in nombres){
//        println("Nombre invitado: $nombre")
//    }

//    TIP EXTRA
//    ciclo infinito con for
//    for(elemento in generateSequence{true}){}

//    val tareas = mutableListOf("Estudiar", "Desbloquear")
//
//    tareas.add("Almorzar")
//    tareas.remove("Estudiar")
//
//    for (tarea in tareas) {
//        println(tarea)
//    }

    // *** ARRAYS ***
//    val diasSemana = arrayOf("Lunes", "Martes")
//
//    println(diasSemana[0])


    // *** MAPS ***
//    val edades = mapOf(
//        "Ana" to 25,
//        "Luis" to 28,
//        "Marta" to 40
//    )
//
//    println(edades["Luis"])

//    val productos = mutableMapOf(
//        "laptop" to 15000.0,
//        "mouse" to 500.0
//    )
//
//    productos["Teclado"] = 800.0
//
//    println(productos)

}



// *** FUNCIONES USADAS ***

//fun saludar(){
//    println("Hola desde la función!")
//}

//fun saludar(nombre: String, ){
//    println("Hola ${nombre} desde la función!")
//}

//fun saludar(nombre: String, edad: Int, ){
//    println("Hola ${nombre} desde la función! Tienes ${edad} años")
//}

//fun sumar(a: Int, b: Int): Int{
//    return a + b
//}

//fun multiplicar(a: Int, b: Int): Int = a * b