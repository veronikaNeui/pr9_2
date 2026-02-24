import models.*

fun main() {
    println("СИСТЕМА ВСТУПИТЕЛЬНЫХ ЭКЗАМЕНОВ")

    // Ввод данных преподавателей
    println("\nВВОД ДАННЫХ ПРЕПОДАВАТЕЛЕЙ")

    println("Преподаватель математики:")
    print("Имя: ")
    val mathTeacherName = readLine().toString()
    print("Возраст: ")
    val mathTeacherAge = readSafeInt()

    println("\nПреподаватель физики:")
    print("Имя: ")
    val physicsTeacherName = readLine().toString()
    print("Возраст: ")
    val physicsTeacherAge = readSafeInt()

    // Создаем преподавателей
    val teacherMath = Teacher(mathTeacherName, mathTeacherAge, "Математика")
    val teacherPhysics = Teacher(physicsTeacherName, physicsTeacherAge, "Физика")

    // Создаем экзамены
    val mathExam = Exam("Математика", teacherMath)
    val physicsExam = Exam("Физика", teacherPhysics)

    // Создаем систему приема
    val admissionSystem = AdmissionSystem()

    // Ввод количества абитуриентов
    println("\nРЕГИСТРАЦИЯ АБИТУРИЕНТОВ")
    print("Сколько абитуриентов зарегистрировать? ")
    val numEntrants = readSafeInt()

    // Регистрация абитуриентов
    repeat(numEntrants) { index ->
        println("\nАбитуриент №${index + 1}:")
        print("Имя: ")
        val name = readLine().toString()
        print("Возраст: ")
        val age = readSafeInt()
        print("Факультет: ")
        val faculty = readLine().toString()

        val entrant = Entrant(name, age, faculty)
        admissionSystem.registerEntrant(entrant)
    }

    // Проведение экзаменов
    println("\nПРОВЕДЕНИЕ ЭКЗАМЕНОВ")

    for (entrant in admissionSystem.getEntrants()) {
        println("\nАбитуриент: ${entrant.name}")
        println("Факультет: ${entrant.faculty}")
        println("Какой экзамен сдаете?")
        println("1. Математика")
        println("2. Физика")
        print("Выберите (1 или 2): ")

        when (val choice = readSafeInt()) {
            1 -> {
                print("Оценка по математике (0-100): ")
                val score = readSafeInt()
                mathExam.takeExam(entrant, score)
            }
            2 -> {
                print("Оценка по физике (0-100): ")
                val score = readSafeInt()
                physicsExam.takeExam(entrant, score)
            }
            else -> {
                println("Неверный выбор!")
                entrant.examScore = 0
            }
        }
    }
    // Подсчет результатов
    println("\nПОДСЧЕТ РЕЗУЛЬТАТОВ")
    admissionSystem.calculateAverageScore()

    // Зачисление
    println("\nЗАЧИСЛЕНИЕ")
    print("Введите проходной балл: ")
    val passingScore = readSafeInt()
    admissionSystem.determineEnrolled(passingScore)

}


//Безопасное чтение целого числа
fun readSafeInt(): Int {
    while (true) {
        try {
            return readLine()!!.toInt()
        } catch (e: NumberFormatException) {
            print("Ошибка! Введите число: ")
        }
    }
}
