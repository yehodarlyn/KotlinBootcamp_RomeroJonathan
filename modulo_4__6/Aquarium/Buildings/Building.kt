package modulo_4__6.Aquarium.Buildings
//quiz 11 clases genericas
//Crea una jerarquía de tipos o clases. El tipo o clase padre es genérico y los subtipos o subclases son especializaciones.
//Existe al menos una propiedad compartida entre las clases o tipos, y su valor varía en función del subtipo (de lo contrario, no tendría sentido tener subtipos).
//A continuación, tenemos una clase que utiliza todos los subtipos y realiza acciones diferentes en función de los valores de las propiedades de cada subtipo.
//Pongamos esto en práctica utilizando materiales de construcción y un edificio que necesita ciertas cantidades de esos materiales.
//
//Crea un nuevo paquete y un nuevo archivo y llámalos «Edificios».

open class BaseBuildingMaterial {
    open val numberNeeded = 1
}

class Wood : BaseBuildingMaterial() {
    override val numberNeeded = 4
}

class Brick : BaseBuildingMaterial() {
    override val numberNeeded = 8
}


class Building<out T : BaseBuildingMaterial>(
    //Quiz 12
    //evaluar in or out
    //val buildingMaterial: T,
    val material: T

) {

    val baseMaterialsNeeded = 100


    val actualMaterialsNeeded =
        baseMaterialsNeeded * material.numberNeeded

    fun build() {
        println(
            "$actualMaterialsNeeded " +
                    "${material::class.simpleName} required"
        )
    }
}

//quiz 13
//Crea una función genérica para el tipo BaseBuildingMaterial y llámala isSmallBuilding,
// que tome como argumento un Building con un material de construcción T. Si los materiales necesarios
// son menos de 500, muestra «edificio pequeño»; en caso contrario, muestra «edificio grande».
fun <T : BaseBuildingMaterial> isSmallBuilding(building: Building<T>) {
    if (building.actualMaterialsNeeded < 500) println("Small building")
    else println("large building")
}

fun main() {

    val wood = Wood()

    val building = Building(wood)

    building.build()

    isSmallBuilding(Building(Brick()))
}

