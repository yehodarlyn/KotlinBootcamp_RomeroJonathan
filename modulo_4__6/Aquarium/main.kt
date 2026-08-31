package modulo_4__6.Aquarium

fun main(args: Array<String>) {
    buildAquarium()

    val spice = Spice("Curry", "spicy")
    //lista de objetos Spice
    val spices = listOf(
        Spice("Curry", "mild"),
        Spice("Pepper", "medium"),
        Spice("Cayenne", "spicy"),
        Spice("Habanero", "very spicy"),
        Spice("Salt")

    )

    //revisar cada objeto de la listaa
    val spicyOrLess = spices.filter {
        it.heat <= 5
    }

    println("\nSpices with heat <= 5:")

    spicyOrLess.forEach {
        println("${it.name}: ${it.heat}")
    }

    val salt = makeSalt()

    println("\nSalt: ")
    println("${salt.name} - ${salt.spiciness}")


    makeFish()
}

fun buildAquarium() {
    val myAquarium = Aquarium()

    print("Length: ${myAquarium.length} " +
            "Width: ${myAquarium.width} " +
            "Height: ${myAquarium.height}")
    myAquarium.height = 80

    println("Height: ${myAquarium.height} cm")

    println("Volume: ${myAquarium.volume} liters")

    //Quiz #1 clases e instancias
    val simpleSpice = SimpleSpice()
    println("${simpleSpice.spiceName} ${simpleSpice.heat}")

    val smallAquarium = Aquarium(20, 15, 30)
    print("Small Aquarium: ${smallAquarium.volume} liters")

    val myAquarium2 = Aquarium(numberOfFish = 9)

    println("Small Aquarium: ${myAquarium2.volume} liters with " +
            "length ${myAquarium2.length} " +
            "width ${myAquarium2.width} " +
            "height ${myAquarium2.height}")

}

fun feedFish(fish: FishAction){
    fish.eat()
}

fun makeFish(){
    val shark = Shark()
    val pleco= Plecostomus()

    println("Shark: ${shark.color} \n Plecostomus: ${pleco.color}")
    shark.eat()
    pleco.eat()

}