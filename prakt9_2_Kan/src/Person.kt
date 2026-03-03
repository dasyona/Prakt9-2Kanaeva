package models

open class Person(val name: String, val age:Int) {
    open fun displayInfo() {
        println("имя: $name, возраст: $age")
    }
}