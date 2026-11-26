data class Student(val name: String, val percentage: Double)

fun main() {

    // 1. LIST
    val list = listOf(10, 20, 30)
    val mList = mutableListOf(10, 20, 30)

    mList.add(40)
    mList.remove(10)

    println("Read-only List: $list")
    println("Mutable List: $mList")
    println("Contains 20: ${mList.contains(20)}")

    // 2. SET
    val set = setOf(1, 2, 3)
    val mSet = mutableSetOf(1, 2, 3)

    mSet.add(4)
    mSet.remove(2)

    println("\nRead-only Set: $set")
    println("Mutable Set: $mSet")
    println("Contains 3: ${mSet.contains(3)}")

    // 3. MAP
    val map = mapOf(1 to "A", 2 to "B")
    val mMap = mutableMapOf(1 to "A", 2 to "B")

    mMap[3] = "C"
    mMap.remove(1)

    println("\nRead-only Map: $map")
    println("Mutable Map: $mMap")
    println("Get key 2: ${mMap[2]}")

    // 4. MAP, FILTER AND REDUCE
    val numbers = listOf(1, 2, 3, 4, 5)

    val doubled = numbers.map { it * 2 }
    println("\nMap: $doubled")

    val even = numbers.filter { it % 2 == 0 }
    println("Filter: $even")

    val sum = numbers.reduce { a, b -> a + b }
    println("Reduce (Sum): $sum")

    // 5. SORT STUDENTS BY PERCENTAGE
    val students = listOf(
        Student("Aman", 85.0),
        Student("Rahul", 70.0),
        Student("Priya", 95.0)
    )

    val sorted = students.sortedBy { it.percentage }

    println("\nSorted Students:")
    sorted.forEach {
        println("${it.name} - ${it.percentage}")
    }

    // 6. GROUP BY
    val groups = students.groupBy {
        if (it.percentage >= 80) "Good Marks"
        else "Needs Improvement"
    }

    println("\nGrouped Students:")

    groups.forEach { (category, studentList) ->
        println("$category:")

        studentList.forEach {
            println("${it.name} - ${it.percentage}%")
        }
    }
}
