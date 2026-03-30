fun main() {
    val year = 1900

    if(year % 4 == 0 && year % 100 != 0 || year % 400 == 0){
        println("The year is $year is a leap year")
    }
    else{
        println("The year $year is not a leap year")
    }
    
}