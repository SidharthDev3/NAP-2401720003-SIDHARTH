data class Course(
    val name: String,
    val students: Int,
    val fee: Double?
)

fun Course.showFee(): String{
    return if(fee!=null){
        "Fee Rs. $fee"
    }else{
        "Fee not available"
    }
}

fun main(){
    val courses = listOf(
        Course("Kotlin",28,75000.00),
        Course("Java",40,60000.00),
        Course("Go",60,80000.00),
        Course("Clojure",55,20000.00),
        Course("F#",60,40000.00)
    )

    
    val courseNames = courses.map{it.name}
    println("Course Names: $courseNames")

    val popularCourses = courses.filter{it.students >= 30}
    println("Popular Course: $popularCourses")

    val totalStudents = courses.map { it.students }.reduce { total, students -> total + students }
    println("Total Students: $totalStudents")

    val groupedCourses = courses.groupBy { it.category }
    println("Courses Grouped by Category:")
    groupedCourses.forEach { (category, courseList) ->
        println("$category : ${courseList.map { it.name }}")
    }

    println("Course Details:")
    courses.forEach {
        println("${it.name} - ${it.showFee()}")
        println("Popular: ${it.isPopular()}")
    }

    val report = courseReport {
        title = "Course Registration Report"
        description = "Details of all available courses"
    }

    println("$report")
}
class CourseReport {
    var title: String = ""
    var description: String = ""
}

fun courseReport(block: CourseReport.() -> Unit): CourseReport {
    return CourseReport().apply(block)
}
