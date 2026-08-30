package modulo_1__3

fun main() {
    //existen dos tipos de variables
    //val que es inmutable
    //var que es cambiante
    val texto : String = "Hola Kotlin"
    val numero : Int = 5
    var numero2 : Int = 10
    println(texto)
    println(numero)

    //indicar que una variable puede ser nulo '?'
    val nulo : Int? = null
    println(nulo)

    //Quiz practice time
    //1 reproduccion de peces
    println(2.plus(71).plus(233).minus(13).div(30).plus(1))
    //2 switch color rainbowCOlor
    var rainbowColor = "rainbow"
    rainbowColor =  "blue"
    val blackColor = "black"
    //blackColor = "white" //error
    //3 usando null en variables
    var greenColor = null
    var blueColor : Int? = null
    //4 CREAR LISTAS USANDO NULL
    listOf(null, null)
    var list: List<String?> = listOf(null, null)
    var list2:List<String?>? = null
    //5 crear variable que admita nulos
    val nullTest: Int? = null
    println(nullTest?.inc() ?:0)

    //Quiz Strings Practice Time
    //1 anidar variables con texto
    val trout = "trucha"
    var haddot = "eglefino"
    var snapper = "pargo"
    println("De los peces que mas me gusta comer es el $snapper , nunca he probado el $haddot y no me gusta la $trout")
    //2 usar when
    var fishName = "pargo"
    when (fishName.length) {
        0 -> println("Fish name is empty")
        in 3..12 -> println("Good fish name")
        else -> println("OK fish name")

    }

    //mutableListOf puede ser manipulable aunque sea declarada con val, val solo aplica a la referencia
    val miLista = mutableListOf(5,4,3,2,1)
    //miLista = mutableListOf(9,10,11,12,13,14,15,16,17,18,19)
    miLista.remove(5)

    //declaracion de arreglo
    val array = arrayOf(1,2,3,4,5)
    array[0] = 2
    for(i in array) {
        println(i)
    }

    //Quiz Arreglos y Ciclos Practice Time
    //Crea una matriz de números enteros llamada «numbers», con valores del 11 al 15.
    //Crea una lista mutable vacía para cadenas de caracteres.
    //Escribe un bucle «for» que recorra la matriz y añada a la lista la representación como cadena de cada número.
    val numbers = arrayOf(11,12,13,14,15)
    val strings = mutableListOf<String>()
    for (number in numbers) {
        strings.add(number.toString())
    }
    println(strings)


    var lista : MutableList<Int> = mutableListOf()
    for (i in 0..100 step 7){
        lista.add(i)
    }
    print(lista)







}