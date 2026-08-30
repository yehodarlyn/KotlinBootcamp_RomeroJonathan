package modulo_1__3

fun main(){
    val spices = listOf("curry", "pepper", "cayenne", "ginger", "red curry", "green curry", "red pepper")
    //Crea un filtro que obtenga todos los curries y los ordene por longitud de cadena.
    println(spices.filter{it.contains("curry")}.sortedBy { it.length })
    //Filtra la lista de especias para devolver todas las especias que comienzan con 'c' y terminan en 'e'. Hazlo de dos maneras diferentes.
    println(spices.filter { it.startsWith("c") && it.endsWith("e") })
    //Tome los primeros tres elementos de la lista y devuelva los que comienzan con 'c'.
    println(spices.take(3).filter { it.startsWith("c") })
}