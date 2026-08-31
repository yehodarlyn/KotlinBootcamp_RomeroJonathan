package modulo_4__6.Aquarium.Pairs

import jdk.javadoc.internal.doclets.formats.html.markup.HtmlStyles
import java.util.Random


//quiz 7 pares
//crear una clase book en formato pair que contenga metodos y propiedades
class Book(val titulo: String, val autor: String, val anho: Int, var pages: Int) {
    //val title: String

    //quiz 10 funciones de extension
    //modificar la clasee book y anadir
    fun getTituloAutor(): Pair<String, String> {
        return (titulo to autor)
    }

    fun getAnhoTituloAutor(): Triple<String, String, Int> {
        return Triple(titulo, autor, anho)
    }

    fun Book.weight() : Double {
        return (pages * 1.5)
    }


    fun Book.tornPages(torn: Int) = if (pages >= torn) pages -= torn else pages = 0
    class Puppy() {
        fun playWithBook(book: Book) {
         //   book.tornPages(Random().nextInt(12))
        }
    }
}

//crear la clase puppy quiz 10



//Quiz 9 constantes
//Crea una constante de nivel superior que represente el número máximo de libros que una persona puede sacar en préstamo.
const val MAX_NUMBER_BOOKS = 20

fun canBorrow(hasBooks: Int): Boolean {
    return (hasBooks < MAX_NUMBER_BOOKS)
}

object Constants {
    const val BASE_URL = "http://www.turtlecare.net/"
}

fun printUrl() {
    println(Constants.BASE_URL + HtmlStyles.title + ".html")
}

object url{
    val BASE_URL = "http://www.turtlecare.net/"
}


fun main(args: Array<String>) {

    val book = Book("percy jacks", "guiller", 0, 4)
    val bookTituloAutor = book.getTituloAutor()
    val bookAnhoTituloAutor = book.getAnhoTituloAutor()

    println("aqui esta tu libro ${bookTituloAutor.first} by ${bookTituloAutor.second}")

    println("aqui esta tu libro ${bookAnhoTituloAutor.first} " +
            "por ${bookAnhoTituloAutor.second} written in ${bookAnhoTituloAutor.third}")

    //Quiz 8 crear un set de libros
    //usar collections
    val allBooks = setOf(
        "Hamlet",
        "Macbeth",
        "Romeo and Juliet",
        "Othello"
    )
    val library = mapOf(
        "William Shakespeare" to allBooks
    )
    val hasHamlet = library.any {
        it.value.contains("Hamlet")
    }
    val moreBooks = mutableMapOf(
        "La tempestad" to "William Shakespeare"
    )
    moreBooks.getOrPut("Hamlet") {
        "William Shakespeare"
    }

    val puppy = Book.Puppy()
  //  val book = Book("Oliver Twist", "Charles Dickens", 1837, 540)

    while (book.pages > 0) {
        puppy.playWithBook(book)
    //    println("${book.pages} left in ${book.title}")
    }
    //println("Sad puppy, no more pages in ${book.title}. ")


}