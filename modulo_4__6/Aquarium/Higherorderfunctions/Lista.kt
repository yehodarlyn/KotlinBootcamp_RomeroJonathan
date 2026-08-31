package modulo_4__6.Aquarium.Higherorderfunctions
//quiz 15
//Crea una extensión para `List` utilizando una función de orden superior que devuelva todos los
// números de la lista que sean divisibles por 3. Empieza creando una función de
// extensión para `List` que tome una lambda de tipo `Int` y la aplique a cada elemento de la lista. Cuando la
// lambda devuelva cero, incluye el elemento en el resultado. Por ejemplo, esta lista:
val numbers = listOf<Int>(
    1, 2, 3, 4, 5, 6, 7, 8, 9, 0
)

fun List<Int>.filterByCondition(
    operation: (Int) -> Int
): List<Int> {

    //lista donde guardaremos los resultados
    val result = mutableListOf<Int>()

    //recorre todos los elementos de la lista
    for (item in this) {

        //  lambda
        //si devuelve 0, agregamos el numero
        if (operation(item) == 0) {
            result.add(item)
        }
    }

    //devolver la lista resultante
    return result
}


fun main() {

    val divisibleByThree = numbers.filterByCondition {
        it % 3
    }

    println(divisibleByThree)
}

