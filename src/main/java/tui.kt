fun getStudentDetails() : Student {
    println("Enter the student's name : ")
    val name = readln()
    println("Enter the student's course : ")
    val course = readln()
    println("Enter the student's mark : ")
    val mark = readln()
    val student = Student(name, course, mark)
    return student
}