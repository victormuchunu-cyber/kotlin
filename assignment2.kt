// . Using if statements or when statement, create a program to find if given year is leap or not 2. Using if statements check if a given number is ODD or Even
// . Kotlin program to check if a year is a leap year (using if)
fun main() {

    print("Enter a year: ")
    val year = readLine()!!.toInt()

    if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
        println("$year is a Leap Year")
    } else {
        println("$year is NOT a Leap Year")
    }
}

// 2. Kotlin program to check if a number is Odd or Even
fun main() {

    print("Enter a number: ")
    val number = readLine()!!.toInt()

    if (number % 2 == 0) {
        println("$number is Even")
    } else {
        println("$number is Odd")
    }
}
