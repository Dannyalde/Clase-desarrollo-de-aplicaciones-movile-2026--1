package com.example.preparacionclases


fun main(){


//name(name = readln())
//animal(animal = readln())

    //exampleBest(34, true)
    animaWhen("Perro")
}

fun name(name : String){

    if (name == "Pedro"){
        println("El nombre es Pedro")
    }else{
        println("El nombre no es Pedro")
    }

}

fun animal(animal: String){

    if(animal == "Perro"){
        println("El animal es un perro")
    }else if (animal == "Gato"){
        println("El animal es un Gato")
    }else if (animal== "Conejo"){
        println("El animal es un conejo")
    }else{
        println("El animal no esta catalogado")
    }
}

fun example (age: Int, ok: Boolean){

    if (age>18){
        if(ok){
            println("Permiso aceptado")
        }
    }

}

fun exampleBest (age: Int, ok: Boolean){


    //if(age>10 && ok) println("Permiso aceptado")
    println("Resultado: ${if (age >= 18 && ok) "Permiso aceptado" else "Permiso denegado"}")
}

fun animaWhen(animal: String){

    when (animal){
        "Perro" -> print("Es un Perro")
        "Gato" -> print("Es un Gato")
        "Conejo" -> print("Es un Conejo")
        else -> print("No esta catalogado el animal")
    }

}