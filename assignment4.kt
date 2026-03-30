fun main() {
// Create a function that accepts parameter that is able to do the convertion of degree celcius into farenhe...
fun Temp(celsius : Double){
    val fahrenheit = (celsius * 9/5) + 32
    println("$celsius °C is equal to $fahrenheit °F")
}
Temp(25.0)

// Create a function that is able to calculate the compound interest of a person.
fun CompoundInterest(principal :Double, rate :Double, time:Int){
    val amount = principal * Math.pow((1 + rate/100), time.toDouble())
    val CI = amount - principal
    println("CompoundInterest is : $CI")
}
CompoundInterest(10000.0, 10.0, 2)
// Research on inherintance in kotlin. Come up with an example of a program

// Inheritance allows one class (child/subclass) to acquire properties and functions from another class (parent/superclass).
// It helps reuse code and organize programs better.
open class Vehicle {

    open fun move() {
        println("The vehicle is moving")
    }
}

class Car : Vehicle() {

    override fun move() {
        println("The car is driving on the road")
    }
}

class Bicycle : Vehicle() {

    override fun move() {
        println("The bicycle is being pedaled")
    }
}

fun main() {

    val car = Car()
    val bike = Bicycle()

    car.move()
    bike.move()

}
}
