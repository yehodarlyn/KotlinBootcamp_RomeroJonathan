package modulo_4__6.Aquarium
//Quiz 2 clases

class Spice(val name: String, val spiciness: String = "mild") {
    val heat: Int
        get() = when(spiciness){
            "mild" -> 1
            "medium" -> 3
            "spicy" -> 5
            "very spicy" -> 7
            "extremely spicy" -> 10
            else -> 0
        }

    init {
        println("Spice: $name, Spiciness: $spiciness, Heat: $heat")
    }
}

fun makeSalt(): Spice {
    return Spice("Salt")
}