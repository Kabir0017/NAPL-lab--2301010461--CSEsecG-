data class Student(val name: String, val percentage: Double)

fun main() {
    val students = listOf(
        Student("Kabir", 91.5),
        Student("Tushar", 32.0),
        Student("Nikhil", 76.5),
        Student("Rachit", 45.0)
    )

    val passed = students.filter { it.percentage >= 40 }.map { it.name }
    println("Passed Students: $passed")

    val sorted = students.sortedByDescending { it.percentage }.map { it.name }
    println("Students in Descending Order: $sorted")

    val average = students.map { it.percentage }.average()
    println("Average Percentage: $average")

    val groups = students.groupBy {
        if (it.percentage >= 40) "Pass" else "Fail"
    }

    println("Pass: ${groups["Pass"]?.size ?: 0}")
    println("Fail: ${groups["Fail"]?.size ?: 0}")
}