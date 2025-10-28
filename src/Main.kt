
fun main() {

    println("Ejercicio 1: Variable y tipos");
    val a: Int = 2;
    val b: Double = 2.2;
    val c: String = "Hello World";
    val d: Boolean = true;
    val e: Char = 's';
    println(" $a $b $c $d $e");

    val nombre = "juan";
    var edad:Int = 12;
    println("Ejercicio 2: COnversion de tipos");
    println("Ingresa el valor de la temperatura en celsius");
    var entrada =readLine()!!.toDouble();
    fun convertirTemperatura(celsius: Double): Double{
        var farenheit:Double = 0.0;
        farenheit = (celsius * 1.8)+32;
        return farenheit;
    }
    println( "El valor convertido es igual a "+convertirTemperatura(entrada));

    println("Ejercicio 3: Expresiones y condiciones");
    fun esPar(numero: Int) = numero % 2==0;
    if (esPar(a)) {
        println("El $a es par")
    }else{
        println("El $a es impar")
    }














}