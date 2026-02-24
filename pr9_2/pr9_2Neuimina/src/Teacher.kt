package models

class Teacher (
    name: String,
    age: Int,
    val subject: String): Person(name, age) {
    override fun displayInfo() {
        println("Преподаватель: $name, Предмет: $subject")
    }
}
