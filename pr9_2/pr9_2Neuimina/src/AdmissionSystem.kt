package models

class AdmissionSystem {
    private val entrants = mutableListOf<Entrant>()  // Список всех абитуриентов
    //Метод для регистрации абитуриента
    fun registerEntrant(entrant: Entrant) {
        entrants.add(entrant)
        println("Абитуриент ${entrant.name} зарегистрирован на факультет ${entrant.faculty}")
    }
    //Метод для подсчета среднего балла всех абитуриентов
    fun calculateAverageScore(): Double {
        if (entrants.isEmpty()) {
            println("Нет зарегистрированных абитуриентов")
            return 0.0
        }
        val totalScore = entrants.sumOf { it.examScore }
        val average = totalScore.toDouble() / entrants.size
        println("\nСредний балл всех абитуриентов: ${"%.2f".format(average)}")
        return average
    }
     //Метод для определения зачисленных абитуриентов
     //Зачисляются те, у кого балл выше или равен проходному
    fun determineEnrolled(passingScore: Int) {
        println("\nРЕЗУЛЬТАТЫ ЗАЧИСЛЕНИЯ (проходной балл: $passingScore)")

        var enrolledCount = 0
        for (entrant in entrants) {
            entrant.isEnrolled = entrant.examScore >= passingScore
            if (entrant.isEnrolled) enrolledCount++

            // Красивый вывод результата
            val status = if (entrant.isEnrolled) "ЗАЧИСЛЕН" else "НЕ ЗАЧИСЛЕН"
            println("${entrant.name} (${entrant.faculty}): ${entrant.examScore} баллов - $status")
        }

        println("\nИтого зачислено: $enrolledCount из ${entrants.size}")
    }

    //Метод для вывода статистики по факультетам
    fun showFacultyStatistics() {
        val facultyGroups = entrants.groupBy { it.faculty }

        println("\nСТАТИСТИКА ПО ФАКУЛЬТЕТАМ")

        for ((faculty, students) in facultyGroups) {
            val average = students.map { it.examScore }.average()
            val enrolled = students.count { it.isEnrolled }
            println("Факультет: $faculty")
            println("Студентов: ${students.size}")
            println("Средний балл: ${"%.2f".format(average)}")
            println("Зачислено: $enrolled")
            println()
        }
    }
    fun getEntrants(): List<Entrant> = entrants
}
