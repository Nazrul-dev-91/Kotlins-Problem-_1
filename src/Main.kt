class Student(val name: String, val id: String, val department: String) {

    fun displayInfo() {
        println("Student Details:")
        println("Name: $name")
        println("ID: $id")
        println("Department: $department")
    }
}

fun main() {
    val student1 = Student("Alice Johnson", "S12345", "Computer Science")
    student1.displayInfo()
}