
fun main() {

    // 1. Hello Kotlin
    println("Hello Kotlin!!!")

    // 2. Employee Bonus
    print("Enter department (IT/HR/Other): ")
    val dept = readln().uppercase()

    print("Enter experience: ")
    val years = readln().toInt()

    print("Enter salary: ")
    val salary = readln().toDouble()

    val rate = when {
        dept == "IT" && years > 5 -> 0.20
        dept == "HR" && years > 3 -> 0.15
        else -> 0.10
    }

    println("Bonus Amount = ${salary * rate}")

    // 3. Average of Digits
    print("Enter an integer: ")
    var n = kotlin.math.abs(readln().toLong())
    var sum = 0
    var count = 0

    while (n > 0) {
        sum += (n % 10).toInt()
        count++
        n /= 10
    }

    val avg = if (count > 0) sum.toDouble() / count else 0.0

    println("Average of Digits = $avg")
}
