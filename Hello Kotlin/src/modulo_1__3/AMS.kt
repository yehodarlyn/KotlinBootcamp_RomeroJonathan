package modulo_1__3

import java.util.Calendar

fun main(args: Array<String>) {
    var fortune: String
    val mood = "happy"
    val weather = "sunny"
    val temperature = 25

    for (i in 1..10) {
        fortune = getFortune(getBirthday())
        println("\nYour fortune is: $fortune")

        if (fortune.contains("Take it easy")) break
    }
    //Quiz Funciones
    //1 crear funcion dayofweek
    dayOfWeek()

//Ejercicio Greetings Kotlin
    print("ingresa la hora> ")
    val hora= readLine()!!.toIntOrNull() ?:0


    if (hora < 12) {
        println("Buenos dias, kotlin")
    }else{
        println("Buenas noches, kotlin")
    }

   // val fortune = getFortuneCookie()
    //print("Your fortune is: $fortune")
    println(whatShouldIDoToday(mood, weather, temperature))

}

// 2 En el cuerpo de la función dayOfWeek(), responde a la pregunta mostrando el día de la semana actual.
fun dayOfWeek() {
    println("What day is it today?")
    when(Calendar.getInstance().get(Calendar.DAY_OF_WEEK)) {
        Calendar.SUNDAY -> println("Today is Sunday")
        Calendar.MONDAY -> println("Today is Monday")
        Calendar.TUESDAY -> println("Today is Tuesday")
        Calendar.WEDNESDAY -> println("Today is Wednesday")
        Calendar.THURSDAY -> println("Today is Thursday")
        Calendar.FRIDAY -> println("Today is Friday")
        Calendar.SATURDAY -> println("Today is Saturday")
        else -> println("es toda")
    }
}
//Quiz fortunecookie
//Crea un programa con una función que devuelva un mensaje de galleta de la suerte que puedas imprimir.

fun getBirthday(): Int {
    print("Enter your birthday: ")
    return readln().toIntOrNull() ?: 1
}
fun getFortuneCookie(): String {
    val fortunes = listOf(
        "Tendras un gran dia!",
        "Cosas buenas te pasaran este dia",
        "Disfruta este gran dia",
        "Mantente humilde y todo mejorara",
        "Hoy es un buen dia de ejercicio reparador",
        "Relajate y disfruta la vida!",
        "Recompensa a tus amigos porque ellos son tu gran tesoro"
    )

    print("Ingresa tu anho de cumple: ")
    val birthday = readln()?.toIntOrNull() ?: 1
    val index = birthday % fortunes.size
    return fortunes[index]
}

//quiz practice time fortune de cumpleanhos
fun getFortune(birthday: Int): String {
    val fortunes = listOf(
        "Tendras un gran dia!",
        "Cosas buenas te pasaran este dia",
        "Disfruta este gran dia",
        "Mantente humilde y todo mejorara",
        "Hoy es un buen dia de ejercicio reparador",
        "Relajate y disfruta la vida!",
        "Recompensa a tus amigos porque ellos son tu gran tesoro"
    )

    return when {
        birthday == 28 || birthday == 31 -> fortunes[0]
        birthday in 1..7 -> fortunes[1]
        else -> fortunes[birthday % fortunes.size]
    }
}

//Ejercicio fit more fish
fun canAddFish(
    tankSize: Double,
    currentFish: List<Int>,
    fishSize: Int = 2,
    hasDecorations: Boolean = true
): Boolean {
    return (tankSize * if (hasDecorations) 0.8 else 1.0) >= (currentFish.sum() + fishSize)
}

//Quiz practice funciones
//Crea un programa que sugiera una actividad en función de diversos parámetros.
fun isWalkTime(mood: String, weather: String) = mood == "sad" && weather == "sunny"
fun isTimeToCasino(mood : String, weather: String) = mood == "happy" && weather == "cloudy"
fun isTimeToFish(temperatura: Int ) = temperatura> 40

fun whatShouldIDoToday(mood: String, weather: String, temperatura: Int = 24): String {
    return when {
        isWalkTime(mood, weather) -> "go for a walk"
        isTimeToCasino(mood, weather) -> "go to the casino"
        isTimeToFish(temperatura) -> "go to swim"
        else -> "stay in ur house"
    }
}
//agregar mas situaciones y actividades
fun isSadAndRainy(mood: String, weather: String) = mood == "sad" && weather == "rainy"

fun isHot(temperature: Int) = temperature > 35

fun isHappyAndSunny(mood: String, weather: String) = mood == "happy" && weather == "sunny"

fun isCold(temperature: Int) = temperature < 10

fun isSad(mood: String) = mood == "sad"
