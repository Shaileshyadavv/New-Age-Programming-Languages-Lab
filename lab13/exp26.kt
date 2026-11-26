fun greet(name: String = "Guest", age: Int = 18) {
    println("Name: $name, Age: $age")
}

// Vararg function
fun numbers(vararg nums: Int) {
    println("Numbers: ${nums.joinToString()}")
}

// Higher-order function
fun calculate(nums: List<Int>, operation: (Int) -> Int) {
    println(nums.map(operation))
}

fun main() {

    // 1. Default Parameters
    greet()
    greet("Rahul", 22)

    // 2. Named Arguments (out of order)
    greet(age = 25, name = "Amit")

    // 3. Vararg Function
    numbers(10, 20, 30, 40, 50)

    // 4. Higher-Order Function
    val list = listOf(1, 2, 3, 4, 5)
    calculate(list) { it * it }
}
