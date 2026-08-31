package modulo_4__6.Aquarium.Decorations

import sun.font.Decoration

fun main( args : Array<String> ) {
    makeDecorations()
}

fun makeDecorations() {
    val d1 = Decorations(rocks = "granits")
    println(d1)
}

data class Decorations(val rocks: String){}