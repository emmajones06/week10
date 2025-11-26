    import org.jetbrains.exposed.v1.jdbc.Database
    import org.jetbrains.exposed.v1.jdbc.transactions.transaction
    import org.jetbrains.exposed.v1.jdbc.SchemaUtils
    import org.jetbrains.exposed.v1.jdbc.selectAll
    import org.jetbrains.exposed.v1.core.eq
    import org.jetbrains.exposed.v1.jdbc.select

    fun main() {
        Database.connect("jdbc:sqlite:wadsongs.db", "org.sqlite.JDBC")
        transaction {
            SchemaUtils.create(Students)
        }
        /*val chosenName = "emma"
        val results = Students.selectAll()
        val specificResults = Students.selectAll().where { Students.name.eq(chosenName) }
        val selectResults = Students.select(Students.id, Students.name)
            .where { Students.course eq chosenName }
        results.forEach {
            println("ID: ${it[Students.id]}, Name: ${it[Students.name]}, Course: ${it[Students.course]}, Mark: ${it[Students.mark]}")
        }*/

    }

    fun addStudent() {
        val student = getStudentDetails()
    }