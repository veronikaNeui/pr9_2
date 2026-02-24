package models

class Exam (
    val subject: String,           // Название экзамена
    val teacher: Teacher           // Преподаватель, принимающий экзамен
) {
    fun takeExam(entrant: Entrant, score: Int) {
        println("${teacher.name} принимает экзамен по $subject у абитуриента ${entrant.name}")

        // Проверяем, что оценка в допустимых пределах (от 0 до 100)
        if (score in 0..100) {
            entrant.examScore = score
            println("Оценка выставлена: $score")
        } else {
            println("Ошибка: оценка должна быть от 0 до 100")
            entrant.examScore = 0
        }
    }
}
