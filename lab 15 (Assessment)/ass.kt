
// 1. Course class
data class Course(
    val id: Int,
    val name: String,
    val instructor: String?,
    val fee: Double,
    val capacity: Int,
    var enrolledCount: Int = 0
)

// 2. Student class with nullable property
data class Student(
    val id: Int,
    val name: String,
    val email: String?,
    val department: String,
    val marks: Int,
    val courses: MutableList<Course> = mutableListOf()
)

// 3. Extension function for Course
fun Course.instructorName(): String {
    return instructor ?: "Not Assigned"
}

// 4. Extension function for Student
fun Student.register(course: Course): String {
    if (course.enrolledCount >= course.capacity) {
        return "Course is full"
    }

    if (courses.any { it.id == course.id }) {
        return "Already registered"
    }

    courses.add(course)
    course.enrolledCount++

    return "Registration successful"
}

// 5. DSL for report generation
class ReportBuilder {
    private val lines = mutableListOf<String>()

    fun title(value: String) {
        lines.add("===== $value =====")
    }

    fun section(value: String) {
        lines.add("\n$value")
    }

    fun line(value: String) {
        lines.add(value)
    }

    fun build(): String {
        return lines.joinToString("\n")
    }
}

fun report(block: ReportBuilder.() -> Unit): String {
    val builder = ReportBuilder()
    builder.block()
    return builder.build()
}

// 6. Main function
fun main() {

    // Create courses
    val c1 = Course(101, "Kotlin", "Rahul", 3000.0, 2)
    val c2 = Course(102, "Java", null, 2500.0, 3)
    val c3 = Course(103, "Python", "Amit", 4000.0, 2)

    // Create students
    val students = listOf(
        Student(1, "Aman", "aman@gmail.com", "CSE", 85),
        Student(2, "Rahul", null, "IT", 35),
        Student(3, "Priya", "priya@gmail.com", "CSE", 75),
        Student(4, "Rohit", null, "IT", 60)
    )

    val courses = listOf(c1, c2, c3)

    // Register students
    println(students[0].register(c1))
    println(students[1].register(c2))
    println(students[2].register(c1))
    println(students[3].register(c3))

    // NULL SAFETY: Safe call and Elvis operator
    println("\nStudent Emails:")

    students.forEach {
        println(it.email?.uppercase() ?: "Email Not Available")
    }

    // MAP: Extract course names
    val courseNames = courses.map { it.name }
    println("\nCourse Names: $courseNames")

    // FILTER: Find students with marks >= 60
    val passedStudents = students.filter { it.marks >= 60 }
    println("Passed Students: ${passedStudents.map { it.name }}")

    // REDUCE: Calculate total course fees
    val totalFees = courses.map { it.fee }.reduce { a, b -> a + b }
    println("Total Course Fees: $totalFees")

    // GROUPBY: Group students by department
    val groupedStudents = students.groupBy { it.department }

    println("\nStudents by Department:")
    groupedStudents.forEach { (department, list) ->
        println("$department: ${list.map { it.name }}")
    }

    // Extension function
    println("\nCourse Instructors:")
    courses.forEach {
        println("${it.name}: ${it.instructorName()}")
    }

    // DSL REPORT
    val result = report {
        title("COURSE REGISTRATION REPORT")

        section("Student Details")
        line("Total Students: ${students.size}")
        line("Passed Students: ${passedStudents.size}")

        section("Course Details")
        line("Total Courses: ${courses.size}")
        line("Total Fees: $totalFees")

        section("Department Details")
        groupedStudents.forEach { (department, list) ->
            line("$department: ${list.size} students")
        }
    }

    println("\n$result")
}
