package models

class Entrant (
    name: String,
    age: Int,
    val faculty: String    // Факультет, на который поступает абитуриент
) : Person(name, age) {

    var examScore: Int = 0      // Оценка за экзамен (по умолчанию 0)
    var isEnrolled: Boolean = false  // Зачислен ли абитуриент
    override fun displayInfo() {
        println("Абитуриент: $name, Факультет: $faculty, Балл: $examScore, Зачислен: $isEnrolled")
    }
}
