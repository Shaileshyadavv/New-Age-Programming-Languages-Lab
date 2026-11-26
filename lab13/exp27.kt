class Student(
    private var rollNo: Int,
    private var name: String,
    private var course: String,
    private var percentage: Double
) {

    // Accept / Update Student Details
    fun acceptData() {
        print("Enter Roll No: ")
        rollNo = readln().toInt()

        print("Enter Name: ")
        name = readln()

        print("Enter Course: ")
        course = readln()

        print("Enter Percentage: ")
        percentage = readln().toDouble()
    }

    // Display Student Details
    fun displayData() {
        println("\n----- Student Details -----")
        println("Roll No: $rollNo")
        println("Name: $name")
        println("Course: $course")
        println("Percentage: $percentage%")
    }
}
fun main() {

    val s1 = Student(0, "", "", 0.0)
    val s2 = Student(0, "", "", 0.0)

    println("Enter First Student Details:")
    s1.acceptData()
    s1.displayData()

    println("\nEnter Second Student Details:")
    s2.acceptData()
    s2.displayData()
}
