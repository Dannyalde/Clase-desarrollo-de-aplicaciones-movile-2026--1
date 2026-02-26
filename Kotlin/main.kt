package com.example.preparacionclases

fun main(){

    sumar()
    sumar2(2,6)

    println("hola a todos")

    // este es un comentario

    /**
     * Estas con mas lineas de
     * Comentario
     */

    // variables numericas

    // int
    val age: Int = 34
    println(age)

    // long
    val num: Long = 10400
    println(num)

    var num2 : Long = 30400
    num2 = 50000

    // float
    val temperature: Float = 23.3f

    // Double
    val example : Double = 450.75


    /**
     * Variables alfanumericas
     */

    // caracter

    val onlyone : Char = 'd'
    val example2 : Char = 4.toChar()

    println(example2)

    // String

    val Name : String = "Danny Jimenez"
    val Univerisity : String = "Unicafam"

    println(onlyone)

    // Bolean
    val single  : Boolean = true
    val single2 : Boolean = false

    // las variables (var) pueden ser modificadas, los valores (val) no

    println("Sumar :")
    println(age + 20)

    // restar, multiplicar, dividir

    println("Multiplicar :")
    println(age * 10)

    println("Dividir :")
    println(age/2)

    println("Restar :")
    println(4-10)


    // contatenar
    println(Name + Univerisity)

    println(Name + age)

    println("El nombre del usuario es $Name")

    val num1 : String = "3"
    val num4 : String = "4"

    println(num1.toInt() + num4.toInt())

}


fun sumar(){

    println(10+3)
}

fun sumar2(num1: Int, num2: Int){

    println(num1+num2)
}
