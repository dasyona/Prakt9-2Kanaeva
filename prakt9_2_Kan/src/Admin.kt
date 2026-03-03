package models

class Admin {
    private val entrants =  mutableListOf<Entrant>()

    fun registerEntrant(entrant:Entrant) {
        entrants.add(entrant)
        println("абитуриент ${Entrant.name} на факультете ${Entrant.faculty}")}

    fun calculateScore(): Double { if (entrants.isEmpty())
    {
        println ("нет поступающих")
        return 0.0
    }
    val totalScore = entrants.sumOf {it.examScore}
    val average = totalScore.toDouble() / entrants.size
    println("Общий ср.балл: ${"%.1f".format(average)}")
    return average}

    fun entrolled(passingScore:Int)
    {
        println("Итоги(проходной балл $passingScore)")

        var entCount = 0
        for (entrant in entrants) {
            entrant.isEntrolled = entrant.examScore >= passingScore
            if (entrant.isEntrolled)
                entCount++

            val result = if (entrant.isEntrolled) "зачислен" else "не зачислен"
            println("${entrant.name} (${entrant.examScore} - $result")

        }

        fun showFacultyStatistics() {
            val Groups = entrants.groupBy {it.faculty}

            println("Статистика")

            for ((faculty,students) in Groups)
            {
                val average = students.map
                {
                    it.examScore}.average()
                val entrolled = students.count { it.isEntrolled }
                println ("факультет: $falulty")
                println("Студентов: ${students.size}")
                println("ср.балл: ${"%.1f".format(average)}")
                println("зачислено: $entrolled ")
                }
            }
        }
    fun getEntrants(): List<Entrant> = entrants
    }

