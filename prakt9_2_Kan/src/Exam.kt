package models

class Exam (
    val Subject: String,
    val teacher: Teacher
        ){
    fun TakeExam(entrant: Entrant,score:Int)
    {
        println("${teacher.name} принимает экзамен у ${entrant.name}")

        if (score in 0..100) {
            entrant.examScore = score
            println("Оценка: $score")}
            else {
                println ("ошибка")
            }

        }

    fun takeExam(entrant: Entrant, score: Int) {

    }

}

