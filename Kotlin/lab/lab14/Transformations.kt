data class Student(
    val name: String, 
    val percentage: Int
)

fun main() {
    val list = listOf(10, 20, 30)
    println("Read-only List: $list")
    println("Contains 20: ${list.contains(20)}")
    println("Element at index 1: ${list[1]}")

    val mList = mutableListOf(10, 20, 30)
    mList.add(40)
    mList.remove(20)
    println("Mutable List: $mList")

    val set = setOf(1, 2, 3, 4)
    println("\nRead-only Set: $set")
    println("Contains 2: ${set.contains(2)}")

    val mSet = mutableSetOf(1, 2, 3)
    mSet.add(4)
    mSet.remove(2)
    println("Mutable Set: $mSet")

    val map = mapOf(1 to "Apple", 2 to "Banana")
    println("\nRead-only Map: $map")
    println("Value of key 1: ${map[1]}")
    println("Contains key 2: ${map.containsKey(2)}")

    val mMap = mutableMapOf(1 to "Apple", 2 to "Banana")
    mMap[3] = "Mango"
    mMap.remove(2)
    println("Mutable Map: $mMap")

    val numbers = listOf(1, 2, 3, 4, 5)

    println("\nOriginal List: $numbers")

    val result1 = numbers.map { it * 2 }
    println("After Map: $result1")

    val result2 = numbers.filter { it > 2 }
    println("After Filter: $result2")

    val result3 = numbers.reduce { a, b -> a + b }
    println("After Reduce: $result3")

    val students = listOf(
        Student("Sidharth", 80),
        Student("Ankit", 60),
        Student("Diwakar", 90),
        Student("Vignesh", 70)
    )

    println("\nOriginal Students:")
    students.forEach {
        println("${it.name} - ${it.percentage}%")
    }

    val sortedStudents = students.sortedBy { it.percentage }
    println("\nSorted Students:")
    sortedStudents.forEach {
        println("${it.name} - ${it.percentage}%")
    }

    val groupedStudents = students.groupBy {
        if (it.percentage >= 75) "Good Marks"
        else "Average Marks"
    }

    println("\nGrouped Students:")
    groupedStudents.forEach { (key, value) ->
        println("$key: $value")
    }
}
