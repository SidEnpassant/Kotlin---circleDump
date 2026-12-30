
//fun main() {
//    val name = "Kotlin"


    // FUNDAMENTAL OR PRIMITIVE DATATYPES
    //    val x = 5 OR
    // val x: Int = 5 // integer
    //    val x: Float = 5f // float
    //    val x: Double = 5.2222  // double numbers
    //    val x: Boolean = true // Boolean
    //    var x: String = "Siddhes" //String
       // can take var when value changing later on in code
    //    x = "Bye Bye"



//    // ARITHMETIC OPERATORS
//    val x = 10
//    val y = 5
//    println(x + y)
//    println(x / y)
//    println(x * y)
//    println(x % y)
//
//    // COMPARISON OPERATORS
//    println(x == y)
//    println(x > y)
//    println(x < y)
//    println("Is $x an even number?: ${x % 2 == 0}")


    // LOGICAL OPERATORS
//    val x = 12
//    val y = 11
////    val areBothEven = x % 2 == 0 && y % 2 == 0
////    val areBothEven = x % 2 == 0 || y % 2 == 0
//    val areBothEven = x % 2 == 0 || y % 2 == 0 && x + y == 25 // && is prioritized here above ||
//    println(areBothEven)


    // USER INPUT
//    println("Enter a number:")
//    val input = readln()
////    val inputAsInteger = input.toInt()
//
//    val inputAsInteger = input.toIntOrNull() ?: 0// nullability
//    // OR
////    val inputAsInteger = input.toIntOrNull()?.inc()// nullability
//
////    val isEven = inputAsInteger % 2 == 0
////    println("Is the number even? $isEven")
//    println("Integer is $inputAsInteger")
//
//    val isEven = inputAsInteger!! % 2 == 0 // !!
//    println("Is the number even? $isEven")




//
//    //IF STATEMENTS , WHEN
//
//    println("Enter a number:")
//    val input = readln()
//    val inputAsInteger = input.toIntOrNull()
//
//    if(inputAsInteger != null){
//        val output = when{
//            inputAsInteger % 2 == 0 -> "THe number s even!"
//            inputAsInteger < 10 -> "The number is less than 10"
//            //in 10..20 ->  "The number is between 10 and 20"
//            else -> "The number is odd and atleast 11"
//        }
////        val output = if(inputAsInteger  % 2 == 0){
////            "The number is even"
////        }else{
////            "The number is odd"
////        }
////        val isEven = inputAsInteger % 2 == 0
////        if(isEven){
////            println("The number is even !")
////        }else{
////            println("The number is odd!")
////        }
////        println("Is the number even? $isEven")
//        println(output)
//    }else{
//        println("Dude, enter a valid number:")
//    }
//




//    //TRY , CATCH , EXCEPTIONS
//
//    println("Enter a number:")
//    val input = readln()
////    throw Exception("Dude what u passed here") // for throwing exceptions
//    val inputAsInteger = try{
//        input.toInt()
//    }catch (e: NumberFormatException){
////    }catch (e: Exception){ // include all kinds of exceptions
//        0
//    } finally { // this piece definitely executed this finally bloc
//
//    }





    // ARRAYS

//    val input = readln()
//    val inputAsInteger = input.toIntOrNull()
//    val favoriteNumbers = intArrayOf(1,2,3,69)
//    if(inputAsInteger != null && inputAsInteger in 0..favoriteNumbers.lastIndex){
//        println("Your number is ${favoriteNumbers[inputAsInteger]}")
//    }else{
//        println("That index doesn't exist")
//    }
    //println(favoriteNumbers[3])





    // LOOPS
//
//    println("How many numbers will you enter?")
//    val amountOfNumbers = readln().toIntOrNull() ?: 0
//    var i = 0
////    var numbers = intArrayOf()
//    var numbers = mutableListOf<Int>()
//
//
//
//    for (i in 0 until amountOfNumbers){
//        println("Enter the number : ${i+1}")
//        val number = readln().toIntOrNull() ?: continue
//        numbers.add(number)
//
//    }
//
////    while (i < amountOfNumbers){
////        println("Enter the number : ${i+1}")
////        val number = readln().toIntOrNull() ?: continue
//////        sum += number
////        numbers.add(number)
////        i++
////    }
//
//    for (number in numbers){
//        println(number)
//    }
//    println("The array or list is $numbers")
//




//    // ITERABLE STRING
//    val input = readln()
////    for (character in input) {
////        println(character)
////    }
//    val reversed = reversed(stringToReverse = input)
//
//    println(reversed)
//    if(input == reversed){
//        println("Thats a palindrome")
//    }
//
//
//}
//
//fun reversed(stringToReverse: String): String{
//    val finalString = buildString {
//        for (i in stringToReverse.lastIndex downTo 0) {
//            append(stringToReverse[i])
//        }
//    }
////    println(finalString)
//    return finalString
//}




fun main(){


    // basic variable operation
    val popcorn = 5 // read only variable , cant change value once given
    var customers = 10 // mutable variable`

    customers++
    println(popcorn)
    println(customers)


    //string
    val people = 20
    println("There are $people people")

    println("There are ${people+1} people")



    //Basic Types
    //Kotlin has ability to infer the type which is called type inference
    var customers1 = 10

    customers1 = 8 // suppose let's say some people left

    customers1 = customers1 + 1 // Example of adding some
    customers1 += 7
    println(customers1)
    //+= , -= , *= , /= , %= are augmented assignment operators


    //Integers
       //Basic types - Byte , Short , int , long
        val year: Int = 2020
        val amount: Long = 350_000_000

    //Unsigned Integers
       //Basic types - UByte , UShort , UInt , ULong
        val score: UInt = 100u
    //Floating point numbers
       //Basic types - Float , Double
        val currentTemp: Float = 24.5f
        val price: Double = 20.5

    //Boolean
        var isEnabled: Boolean = true
    //Characters
        var separator: Char = ','
    //String
        var message: String = "Hello World"




    //COLLECTIONS
        //GROUPING DATA INTO STRUCTURES
        //Lists - Ordered collections of items
        // Sets - Unique unordered collections of items
        // Maps - Sets of key-value pairs where keys are unique and map to only one value

    //LISTS
    //Read only lists
    val readOnlyShapes = listOf("triangle" , "square" , "circle")
    println(readOnlyShapes)

    //Mutable list with explicit type declaration
    val shapes: MutableList<String> = mutableListOf("triangle" , "square" , "circle")
    print(shapes)


    //To prevent unwanted modifications,
    //we can create a read-only view of a mutable list by assigning it to a List:
    //This is also called casting
    val shapes1: MutableList<String> = mutableListOf("triangle", "square", "circle")
    val shapesLocked: List<String> = shapes1




    //SET
    //Only unique and unordered
    //Read only set
    val readOnlyFruit = setOf("Apple" , "Orange" , "Cherry")

    //Mutable set with explicit type declaration
    val fruit: MutableSet<String> = mutableSetOf("Apple" , "Orange" , "Cherry")

    println(fruit)
    println(readOnlyFruit)

    //To prevent unwanted modifications, we can
    // create a read-only view of a mutable set by assigning it to a Set:
    val fruit1: MutableSet<String> = mutableSetOf("apple", "banana", "cherry", "saba")
    val fruitLocked: Set<String> = fruit1

    //to get number of items in set using .count()
    println("This set has ${readOnlyFruit.count()} items")

    //to check if any item there in set using - in
    println("banana" in readOnlyFruit)


    //.add() and .remove() to add or remove items from a mutable set
    fruit1.add("pineapple")
    fruit1.remove("banana")
    println(fruit1)




    //MAP
    //Maps store items as key-value pairs , we access the value by referencing the key
    //Every key in a map must be unique for kotlin to understand what value user want to get
    //Read only map , mapOf
    //Mutable map , mutableMapOf

    //Read-only map
    val readOnlyJuiceMenu = mapOf("apple" to 100 , "kiwi" to 190 , "orange" to 100)
    println(readOnlyJuiceMenu)

    //Mutable map with explicit type declaration
    val juiceMenu: MutableMap<String, Int> = mutableMapOf("apple" to 100 , "kiwi" to 190 , "orange" to 100)
    println(juiceMenu)

    //to asses a value in map
    println("The value of apple juice is: ${readOnlyJuiceMenu["apple"]}")

    //indexed access operator [] to add items to a mutable map:
    juiceMenu["mango"] = 100

    // to remove
    juiceMenu.remove("orange")

    //to count number of items in map
    println("${readOnlyJuiceMenu.count()}")





    println("CONTROL FLOW STATEMENTS CODE START HERE")

    //CONTROL FLOW IN KOTLIN

    // IF & ELSE
    val d: Int
    val check = true

    if (check){
        d = 1
    } else {
       d = 2
    }
    println(d)

    val a = 1
    val b = 2

    println(if(a > b) a else b)


    // WHEN - when we have a conditiona expression with multiple branches
    //To use when : Place the value we want to evaluate with parentheses
    //            : Place the branches within curly braces
    //            : Use -> in each branch to separate each check from the action to take if the check is successful

    val obj = "Hello"

    when (obj) {
        //checks whether obj equals to "1"
        "1" -> println("ONE")
        "2" -> println("TWO")
        "Hello" -> println("Greeting")
        else -> println("Unknown")
    }


    val trafficLightState = "ty" // This can be "Green", "Yellow", or "Red"

    val trafficAction = when {
        trafficLightState == "Green" -> "Go"
        trafficLightState == "Yellow" -> "Slow down"
        trafficLightState == "Red" -> "Stop"
        else -> "Malfunction"
    }

    println(trafficAction)
    // Stop




    //FOR LOOP

    for(number in 1..5){
        //number is the iterator and 1..5 is the range , like between 1 and 5
        println(number)
    }

    val cakes = listOf("carrot" , "Cheese" , "chocolate")
    for(cake in cakes){
        println("Yummy , it's a $cake cake!")
    }


    //WHILE LOOP
    var cakesEaten = 0
    while (cakesEaten < 3) {
        println("Eat a cake")
        cakesEaten++
    }



    var cakesBaked = 0
    while (cakesEaten < 3) {
        println("Eat a cake")
        cakesEaten++
    }
    do {
        println("Bake a cake")
        cakesBaked++
    } while (cakesBaked < cakesEaten)


}





