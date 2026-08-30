package modulo_1__3

fun main() {
    //Quiz lambdas
    //Crea una lambda y asígnala a rollDice, que devuelve el resultado de una tirada de dados (un número entre 1 y 12).
    val rollDice = { side: Int ->
        if(side == 0)0 else (1..side).random()
    }
    //Amplía la lambda para que acepte un argumento que indique el número de caras del dado utilizado para la tirada.
    val rollDice2: (Int) -> Int = { side ->
        if(side == 0) 0 else (1..side).random()
    }
    println(rollDice2(12))
    println(rollDice2(10))
    println(rollDice2(6))
    println(rollDice2(0))
    //Si aún no lo has hecho, modifica la función lambda para que devuelva 0 si el número de caras pasado como argumento es 0.
    //Crea una nueva variable, rollDice2, para esta misma función lambda utilizando la notación de tipo de función.

    //2
    //¿Por qué querrías utilizar la notación de tipo de función en lugar de simplemente la lambda?
    //Crea una función gamePlay() que tome como argumento el resultado de una tirada de dados y lo muestre en pantalla.
    //Pasa tu función rollDice2 como argumento a gamePlay() para generar una tirada de dados cada vez que se llame a gamePlay().
    fun gamePlay(rolldice : (Int)-> Int){
        val roll = rolldice(12)
        println("You rolled a $roll")
    }
    gamePlay(rollDice2)
}