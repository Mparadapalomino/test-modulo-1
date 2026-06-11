fun main(){
    /*// Ejercicio 1
    println("***EJERCICIO 1: ESTUDIANTE***")
    val est1 = Estudiante("Marcelo", 25, 75.0)
    val est2 = Estudiante("Ana", 22, 40.0)
    est1.mostrarInfo()
    println(if (est1.aprobo()) "${est1.nombre} Aprobado" else "${est1.nombre} Reprobado")
    est2.mostrarInfo()
    println(if (est2.aprobo()) "${est2.nombre} Aprobado" else "${est2.nombre} Reprobado")
    // Ejercicio 2
    println("***EJERCICIO 2: RECTANGULO***")
    val rect = Rectangulo(5.0, 3.0)
    println("Área: ${rect.area()}")
    println("Perímetro: ${rect.perimetro()}")*/
    // Ejercicio 3
    println("***EJERCICIO 3: PRODUCTO***")
    val prod = Producto("Paracetamol 500mg", 2.50, 10)
    prod.mostrarInfo()
    prod.vender(4)
    prod.mostrarInfo()
    prod.vender(20) //sin stock
}

/*class Estudiante(val nombre: String, val edad: Int, val nota: Double) {
    fun mostrarInfo() {
        println("Estudiante: $nombre - Edad: $edad - Nota: $nota")
    }
    fun aprobo(): Boolean {
        return nota >= 51.0
    }
}

class Rectangulo(val base: Double, val altura: Double) {
    fun area(): Double {
        return base * altura
    }
    fun perimetro(): Double {
        return 2 * (base + altura)
    }
}*/

class Producto(val nombre: String, val precio: Double, var stock: Int) {
    fun vender(cantidad: Int) {
        if (cantidad > 0 && cantidad <= stock) {
            stock -= cantidad
            val total = precio * cantidad
            println("Vendido: $cantidad unidad(es) de '$nombre' por Bs $total")
        } else {
            println("No se puede vender '$nombre': stock insuficiente o cantidad inválida")
        }
    }
    fun mostrarInfo() {
        println("Producto: $nombre - Precio: Bs $precio - Stock: $stock unidades")
    }
}