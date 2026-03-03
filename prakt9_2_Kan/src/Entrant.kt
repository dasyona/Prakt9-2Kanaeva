package models

class Entrant (
   name: String,
   age: Int,
            val faculty: String = ""
): Person(name,age) {
    var examScore: Int = 0
    var isEntrolled: Boolean = false
    override fun displayInfo() {
        println("Абитуриент: $name, $faculty, $examScore, $isEntrolled")
    }
}