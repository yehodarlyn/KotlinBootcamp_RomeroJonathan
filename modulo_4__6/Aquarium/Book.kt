package modulo_4__6.Aquarium
//Quiz crear clase Book
open class Book(val title: String, val author: String){
    private var currentPage = 0

    open fun readPage() {
        currentPage++
    }

}
class eBook(title: String, author: String, val format: String = "text") : Book(title, author){
    var wordsRead = 0
    override fun readPage() {
        wordsRead += 250
    }
}