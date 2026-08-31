package modulo_4__6.Aquarium

import kotlin.math.roundToInt
import kotlin.math.PI

open class Aquarium(
    var length: Int = 100,
    var width: Int = 20,
    var height: Int = 40
) {

    open var volume: Int
        get() = width * height * length / 1_000
        set(value) {
            height = (value * 1000) / (width * length)
        }

    open var water = volume * 0.9

    constructor(numberOfFish: Int) : this() {
        val water: Int = numberOfFish * 2000
        val tank: Int = (water + water * 0.1).toInt()

        height = tank / (length * width)
    }
}

class TowerTank(): Aquarium() {
    override var water = volume * 0.8

    override var volume: Int
        get() = (width * height * length / 1000 * PI).toInt()
        set(value) {
            height = (value * 1000) / (width * length)
        }
}