fun main() {
    // functions with parameter
    // parameters are inputs that get passedd as arguments when invoking a funtion
    // Note: For parameters YOU specify their data types

    fun greeting (name : String){
        println("Hello $name , Hope you had a good Day?")
    }
    // When the function is invoked, you pass a given name as an argument.
greeting("James")
greeting("Victor")


println("======================")
// Below is an example of a function that is able to calculate the BMI of a person

fun BMI(weight : Double, height: Double){
    val answer = weight /(height * height)

    println("The height of the person is : " +answer)
}
BMI(69.5, 1.73)
BMI(58.6, 1.87)

// Create a function that accepts parameters and checks whether a given number is odd or even
fun OddEven(number :Int){
    if (number % 2 == 0){
        println("The $number is Even")
    }
    else{
        println("The $number is odd")
    }
}
OddEven(9)

}