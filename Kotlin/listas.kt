package com.example.preparacionclases


fun main() {

    /**
     * La listas son estructiras mas dinamicas
     *
     */

    val weekdays = listOf("Lunes", "Martes", "Miercoles", "Jueves", "Viernes", 56, true)
    println(weekdays)
    println(weekdays.subList(0,2))
    println(weekdays[0])

    val mutableList = mutableListOf("apple", "banana")
    println(mutableList)
    mutableList.add("cherry") // Adds to the end
    println(mutableList)
    mutableList.add(0, "apricot") // Adds at a specific index
    println(mutableList)
    mutableList += "Sandía"
    println(mutableList)
    mutableList += listOf("lulo", "piña")
    println(mutableList)
    mutableList.remove("apple")
    println(mutableList)
    mutableList.removeAt(3)


}