
fun main() {

    var name: String = "Sidharth"
    var city: String? = null
    println("Non-nullable String: $name")
    println("Nullable String: $city")
    city = "Delhi"  
    println("Updated City: $city")


    var student: String? = "Ankit"
    println("\nSafe Call Example:")
    println("Name Length: ${student?.length}")
    student = null
    println("Name Length: ${student?.length}")


    var college: String? = null
    val result = college ?: "College name not available"
    println("\nElvis Operator Example:")
    println("College: $result")

    var subject: String? = null
    println("\nNot-null Assertion Example:")
    try {
        println(subject!!.length)
    }
    catch (e: NullPointerException) {
        println("Exception caught: Null value found!")
    }
    
    println("Program continues...")
}
