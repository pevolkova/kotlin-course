package lessons.lesson25.homework

class Person(val name: String, val age: Int) {
    var email: String = ""
}

class Employee(val name: String, val age: Int, val position: String) {
    var email: String = ""
    var department: String = "General"
}

// Задание 1
fun timeTracker(arg: () -> Any): Long {
    val start = System.currentTimeMillis()
    arg()
    return System.currentTimeMillis() - start
}

// Задание 3
fun printPerson(person: Person) {
    with(person) {
        println(
            """
            Name: $name
            Age: $age
            Email: $email
            """.trimIndent()
        )
    }
}

// Задание 6
fun Person?.toEmployee(position: String, depart: String): Employee? {
    return this?.let {
        Employee(it.name, it.age, position).apply {
            email = it.email
            department = depart
        }
    }
}

fun printEmployee(employee: Employee?) {
    if (employee == null) {
        println("Employee: null")
        return
    }
    with(employee) {
        println("Employee: $name, $age, $position, $email, $department")
    }
}

fun main() {
    // Задание 1
    val myFunction = {
        val list = List(10000000) { (0..10000).random() }
        list.sorted()
    }
    println("Время выполнения: ${timeTracker(myFunction)} мс")

    // Задание 2
    val em = Employee("Max", 31, "DevOps").apply {
        email = "max@mail.ru"
        department = "R&D"
    }
    printEmployee(em)

    // Задание 3
    val person1 = Person("Boris", 29).also {
        it.email = "borya@gmail.com"
        printPerson(it)
    }

    // Задание 4
    val employee1 = with(person1) {
        Employee(name, age, "Front dev").also {
            it.email = email
            it.department = "R&D"
        }
    }
    printEmployee(employee1)

    // Задание 5
    val person = Person("Andrew", 32).apply {
        email = "andrew@gm.com"
    }
    val employee = person.run {
        Employee(name, age, "Front dev").also {
            it.email = email
            it.department = "dep2"
        }
    }
    printEmployee(employee)

    // Задание 6
    val nobody: Person? = null
    printEmployee(person.toEmployee("QA", "dep3"))
    printEmployee(nobody.toEmployee("QA", "dep3"))
}