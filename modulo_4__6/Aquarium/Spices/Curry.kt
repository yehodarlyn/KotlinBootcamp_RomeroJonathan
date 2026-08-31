package modulo_4__6.Aquarium.Spices
//parte 1 abstract n interface
interface Grinder {
    fun grind()
}

class Curry(spiciness : String) : Spice("Curry", spiciness), Grinder {
    override fun prepareSpice() {
        println("Preparing Curry")
    }
    override fun grind() {
        println("Grinding Curry")
    }
}