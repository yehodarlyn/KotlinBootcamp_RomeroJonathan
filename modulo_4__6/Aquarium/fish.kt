package modulo_4__6.Aquarium

class Fish(val friendly: Boolean = true, volumeNeeded: Int) {
    val size: Int

    constructor(): this(friendly = false, volumeNeeded = 9) {
        println("running secondary constructor")
    }

    init {
        if (friendly){
            size = volumeNeeded
        } else {
            size = volumeNeeded * 2
        }
    }
    init {
        println("constructor fish of size $volumeNeeded final size ${this.size} ")
    }

    init {
        println("las init block ")
    }
}

fun makeDefaultFish() = Fish(friendly = true, volumeNeeded = 50)

fun fishExample() {
    val fish = Fish(friendly = true, volumeNeeded = 50)
    println("Is the fish friendly? ${fish.friendly}. It needs volume ${fish.size}.")
}
