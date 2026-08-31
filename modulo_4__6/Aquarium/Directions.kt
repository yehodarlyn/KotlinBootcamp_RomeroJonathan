package modulo_4__6.Aquarium
//quiz 14 lambdas
//En este ejercicio, vas a escribir la primera parte de un juego basado en funciones de orden
// superior. Implementarás todo, excepto las funciones de orden superior. Empecemos.
//
//Crea un nuevo archivo.
//Crea una clase de enumeración, «Directions», que contenga las
// direcciones NORTH, SOUTH, EAST y WEST, así como START y END.

    //quiz 15 lambdas
//Crea un «mapa» sencillo para tu juego y, cuando el usuario se mueva, muestra una descripción de su ubicación.
// Ten en cuenta lo siguiente:
//
//Utiliza una clase «Location» que admita un ancho y una altura predeterminados para hacer un seguimiento de la ubicación.
// Un tamaño de 4x4 resulta bastante manejable.
//Puedes crear una matriz como esta:


enum class Directions {
    NORTH, EAST, WEST, SOUTH, START, END
}

class Game {

    var path = mutableListOf(Directions.START)

    val north = {
        path.add(Directions.NORTH)
    }

    val south = {
        path.add(Directions.SOUTH)
    }

    val east = {
        path.add(Directions.EAST)
    }

    val west = {
        path.add(Directions.WEST)
    }

    val end = {
        path.add(Directions.END)
        println("Game Over: $path")
        path.clear()
        false
    }

    fun move(where: () -> Boolean): Boolean {
        return where()
    }

    fun makeMove(direction: String?): Boolean {
        return when (direction) {
            "n" -> move(north)
            "s" -> move(south)
            "e" -> move(east)
            "w" -> move(west)
            else -> move(end)
        }
    }
}

fun main() {

    val game = Game()

    while (game.makeMove(readLine())) {
        print("Enter a direction: n/s/e/w:")
    }
}