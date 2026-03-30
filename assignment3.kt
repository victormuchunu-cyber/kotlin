fun main() {

    // PART 1: Array of 7 counties and loop through them
    val counties = arrayOf(
        "Nairobi",
        "Mombasa",
        "Kisumu",
        "Nakuru",
        "Kiambu",
        "Uasin Gishu",
        "Kilifi"
    )

    println("Counties:")
    for (county in counties) {
        println(county)
    }


    // Assignment 1: For loop from 2000 to 2025
    println("\nYears from 2000 to 2025:")
    for (year in 2000..2025) {
        println(year)
    }


    // Assignment 2: For loop from 100 to 1
    println("\nNumbers from 100 to 1:")
    for (num in 100 downTo 1) {
        println(num)
    }


    // Assignment 1: While loop from -20 to +20
    println("\nNumbers from -20 to +20:")
    var number = -20
    while (number <= 20) {
        println(number)
        number++
    }


    // Assignment 2: While loop for EVEN years from 2000 to 2025
    println("\nEven years from 2000 to 2025:")
    var year = 2000
    while (year <= 2025) {
        if (year % 2 == 0) {
            println(year)
        }
        year++
    }

}