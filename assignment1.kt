// assignment1.kt

fun main() {

    // Addition Program
    println("Enter first number for addition:")
    val num1 = readLine()!!.toInt()

    println("Enter second number for addition:")
    val num2 = readLine()!!.toInt()

    val sum = num1 + num2
    println("Sum = $sum")


    // Subtraction Program
    println("\nEnter first number for subtraction:")
    val num3 = readLine()!!.toInt()

    println("Enter second number for subtraction:")
    val num4 = readLine()!!.toInt()

    val difference = num3 - num4
    println("Difference = $difference")
}













// 1. if Statement

// Executes code only if a condition is true.

val age = 18

if (age >= 18) {
    println("You are an adult")
}






// 2. if - else

// Runs one block if the condition is true, otherwise another.

// val number = 10

if (number % 2 == 0) {
    println("Even number")
} else {
    println("Odd number")
}







// 3. if - else if - else

// Used when checking multiple conditions.

// val marks = 75

if (marks >= 80) {
    println("Grade A")
} else if (marks >= 60) {
    println("Grade B")
} else {
    println("Grade C")
}




// 4. when Statement (Kotlin Alternative to switch)

// when is more powerful than switch in many languages.

// val day = 3

when(day) {
    1 -> println("Monday")
    2 -> println("Tuesday")
    3 -> println("Wednesday")
    else -> println("Other day")
}



// 5. when with conditions
val score = 85

when {
    score >= 80 -> println("Excellent")
    score >= 60 -> println("Good")
    else -> println("Needs improvement")
}