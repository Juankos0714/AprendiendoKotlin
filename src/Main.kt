
fun main() {

    println("Ejercicio 1: Variable y tipos");
    val a: Int = 2;
    val b: Double = 2.2;
    val c: String = "Hello World";
    val d: Boolean = true;
    val e: Char = 's';
    println(" $a $b $c $d $e");

    val nombre = "juan";
    var edad: Int = 12;
    println("Ejercicio 2: COnversion de tipos");
    println("Ingresa el valor de la temperatura en celsius");
    var entrada = readLine()!!.toDouble();
    fun convertirTemperatura(celsius: Double): Double {
        var farenheit: Double = 0.0;
        farenheit = (celsius * 1.8) + 32;
        return farenheit;
    }
    println("El valor convertido es igual a " + convertirTemperatura(entrada));

    println("Ejercicio 3: Expresiones y condiciones");
    fun esPar(numero: Int) = numero % 2 == 0;
    if (esPar(a)) {
        println("El $a es par")
    } else {
        println("El $a es impar")
    }
    println("Ejercicio 4: Máximo de tres números");
    fun mayorDeTres(a: Int, b: Int, c: Int): Int {
        if (a > b && a > c) {
            return a;
        } else if (b > c) {
            return b;
        } else return c;
    }

    println(mayorDeTres(1,2,3));
    println("Ejercicio 5. Función con when");
    fun clasificarNota(nota: Int): String{
        return when (nota){
            in 90..100 -> "Excelente"
            in 70..89 -> "Muy bien"
            in 50..69 -> "Bien"
            else -> "insuficiente"

        }
    }
    println(clasificarNota(72));

    println("Ejercicio 6. Listas e iteraciones");
    val listaNombres = listOf("ana","marta","maria");
    for (nombre in listaNombres){
    println(nombre.uppercase());
    }
    println("Ejercicio 7. Uso de funciones de orden superior");

val listaNumero = listOf(1, 2, 3, 4, 5, 6)
    fun soloPares(listaNumero: List<Int>): List<Int> {
        val numerosPares = listaNumero.filter { it % 2 == 0 }
        return numerosPares
    }
val pares = soloPares(listaNumero)

for (numero in pares) {
    println(numero)
}
    fun alCuadrado(listaNumero: List<Int>): List<Int> {
        val numerosCuadrado = listaNumero.map { it * it}
        return numerosCuadrado
    }
    val cuadrados = alCuadrado(listaNumero)

    for (numero in cuadrados) {
        println(numero)
    }

    fun sumaTotal(listaNumero: List<Int>): Int {
        var total = 0;
        for (numero in listaNumero) {
            total += numero
        }
        return total
    }
    println(sumaTotal(listaNumero))
    println("Ejercicio 8. Función lambda personalizada")
    fun operar(a: Int, b: Int, operacion: (Int, Int) -> Int): Int{
        return operacion(a, b)
    }
    val num1 = 20
    val num2 = 4

    val resultadoSuma = operar(num1, num2) { x, y -> x + y }
    println("suma: $num1 + $num2 = $resultadoSuma")

    val resultadoResta = operar(num1, num2) { x, y -> x - y }
    println("resta: $num1 - $num2 = $resultadoResta")

    val resultadoMultiplicacion = operar(num1, num2) { x, y -> x * y }
    println("multiplicacion: $num1 * $num2 = $resultadoMultiplicacion")

    println("Ejercicio 9. Modelo de datos y función descriptiva");
    data class Usuario(val nombre: String, val edad: Int)
    fun descripcion(usuario: Usuario): String =
        "${usuario.nombre} tiene ${usuario.edad} años"
    println(descripcion(Usuario("Juan",30)));
    println("Ejercicio 10. Listado textual de objetos")
    var listaUsuarios = listOf<Usuario>(Usuario("Juan",21),Usuario("esteban",31),Usuario("Luis",28))
    for (usuario in listaUsuarios) {
        println(descripcion(usuario))
    }

}


























