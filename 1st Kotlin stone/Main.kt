fun main() {
    print("Enter your name: ")
    val name = readln()
    
    print("Enter your age: ")
    val age = readln().toInt()

    println()
    println("Hello, $name!")
    println("You are $age years old!")
    
    if (age >= 18){
        println("You are an adult")
    }
    else{
        println("you are under 18.")
        }
    }