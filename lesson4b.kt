fun main() {
    // below is a function that can be able to add two function.
    fun addition (){
        val number1 = 10
        val number2 = 20
        val sum = number1 + number2
        print("The sum of the numbers is: $sum")
    }
    addition()

    println("============")

    // Create a function that is able to multiply 3 numbers
    fun multiply(){
        val num3 = 2
        val num4 = 4
        val product = num3 * num4
        print("The product of the numbers is: $product")
    }
    multiply()

    // Given two numbers, create a function that is able to find the largest and the smalest of the numbers.
    fun LargettoSmallest(n: Int, v: Int){
        if( n > v){
            println("Largest number is: $n")
            println("The smallest number is:  $v")
        }
        else{
            println("The larget number is: $v")
            println("The smallest number is: $n")
        }
    }
    LargettoSmallest(87, 95)

    // Given 179 minutes, create a function that is able to convert the said minutes into hours and to show the remainder of the minutes.
    fun ToHours(minutes: Int){
        val hours = minutes / 60
        val remainder = minutes % 60
        println("$minutes minute is equal to $hours hour and $remainder minutes")
    }
   ToHours(179)
    
}