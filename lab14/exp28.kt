fun main() {
    // 1. Nullable and Non-nullable Variables
    var name: String = "Shailesh"
    var nickname: String? = null

    println("Non-nullable Name: $name")
    println("Nullable Nickname: $nickname")

    // name = null  // Compile-time error
    nickname = "SK"
    println("Updated Nickname: $nickname")

    // 2. Safe Call Operator (?.)
    var city: String? = "Prayagraj"
    println("\nCity Length: ${city?.length}")

    city = null
    println("City Length: ${city?.length}")

    // 3. Elvis Operator (?:)
    var course: String? = null
    val result = course ?: "Kotlin Programming"

    println("\nCourse: $result")

    // 4. Not-null Assertion Operator (!!)
    var address: String? = null

    try {
        println("\nAddress Length: ${address!!.length}")
    } catch (e: NullPointerException) {
        println("Exception Caught: Cannot access null value!")
    }

    println("Program continues normally.")
}
