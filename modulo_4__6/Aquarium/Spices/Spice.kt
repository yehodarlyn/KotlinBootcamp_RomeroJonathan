package modulo_4__6.Aquarium.Spices

//Quiz 4 Abstraccion e Interfaces
//Parte 2 delegascion
interface SpiceColor{
     val color : Color
}

object YellowSpiceColor : SpiceColor {
    override val color= Color.YELLOW
}

//Quiz 6 enums y sealed clases
enum class Color(val rgb: Int) {
    RED(0xFF0000),
    GREEN(0x00FF00),
    BLUE(0x0000FF),
    YELLOW(0xFFFF00)
}

fun main(){
    val curry = Curry("spicy")

    curry.prepareSpice()

    curry.grind()

    println("Curry color: ${curry.color}")

    val container1 = Spice.SpiceContainer(Curry("mild"))
    val container2 = Spice.SpiceContainer(Curry("spicy"))
}
sealed class Spice(val name: String, val spiciness: String = "mild", color: SpiceColor = YellowSpiceColor) : SpiceColor by color {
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

    abstract fun prepareSpice()
//Quiz 5 Contenedores
    data class SpiceContainer(
        val spice: Spice
    ){
        val label: String
            get() = spice.name
    }

}