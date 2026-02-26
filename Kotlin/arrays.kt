package com.example.preparacionclases

/**
 * Los arrays tienen un tamaño fijo que no se puede modificar
 * se pueden modificar los elementos pero no el tamaño
 */

fun main(){

    val weekdays = arrayOf("Lunes", "Martes", "Miercoles", "Jueves", "Viernes")
    val mixedArray = arrayOf<Any>(1, "hello", 3.14, true)


    println(weekdays.contentToString())
    println(mixedArray.contentToString())
    println(weekdays[0])
    println(weekdays.size)


    for (value in mixedArray.indices){
        println(value)
    }

    for (content in weekdays){
        println(content)
    }

    val fruits = arrayOf("apple", "banana", "cherry", "pitaya", "melon")
    for ((index, value) in fruits.withIndex()) {
        println("The element at $index is $value")
    }

    println(fruits.contentToString())
    println(fruits.joinToString(":"))
    fruits.set(0,"Mangos")

    if (fruits.size <= 4){
       fruits[2]="Peras"
    }

    println(fruits.getOrElse(4) { "No existe la posición 4" })

    println(fruits.contentToString())
}




