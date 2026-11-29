package lessons.lesson22.homework

////Воспроизвести фрагменты кода, которые могут привести к возникновению исключений:
////
////1. NullPointerException

fun convert(arg: Int?): String {
    return (arg as Double).toString()
}

////2. IndexOutOfBoundsException

fun print(printed: List<Double>) {
    printed[8]
}

////3. ClassCastException

fun convertToList() {
    arrayOf(1, 2, 3) as List<*>
}

////4. IllegalArgumentException
//
fun changeString(arg: String) {
    require(arg.length < 5)
}

//
////5. NumberFormatException
//
fun convert1(arg: String): Int {
    return arg.toInt()
}

//
////6. IllegalStateException
//
fun checkState(state: Boolean) {
    check(state)
}
//

//Задание 9. Оберни все вызовы из предыдущего задания в блок try-catch и создай
//для каждого типа ошибки свой catch блок

//Задание 10. Напиши функцию, которая принимает nullable аргумент типа Any и в блоке try/catch выполни набор действий с этим аргументом которые могут потенциально вызвать одно из исключений в этом же порядке:

//1. NullPointerException
//2. IndexOutOfBoundsException
//3. ClassCastException
//4. IllegalArgumentException
//5. NumberFormatException
//6. IllegalStateException
//В блоке catch перехватывай исключение с общим типом Throwable а внутри через when
//определи тип исключения и выведи сообщение с названием исключения. Сразу после
//when выброси перехваченное исключение через throw, чтобы прекратить работу
//программы. Если аргумент функции не вызвал исключение, то выведи текст,
//сообщающий, что переданный аргумент фантастически хорош!
//

fun catchable(arg: Any?) {
    try {
        arg!!
        arg as List<*>
        arg[2]
        require(arg[2] is String)
        check((arg[2] as String).toInt() == 3)
    } catch (e: Throwable) {
        val result = when (e) {
            is NullPointerException -> "It is NullPointerException"
            is ClassCastException -> "It is ClassCastException"
            is IndexOutOfBoundsException -> "It is IndexOutOfBoundsException"
            is NumberFormatException -> "It is NumberFormatException"
            is IllegalArgumentException -> "It is IllegalArgumentException"
            is IllegalStateException -> "It is IllegalStateException"
            else -> "It is unknown exception"
        }
        println(result)
        throw e
    }
    println("We have a fantastically good argument!")
}

//Задание 11. Создай свой тип исключения в отдельном файле, наследуемый от
//AssertionError и принимающий текст. Выброси это исключение в main

class MyAssertionError(message: String) : AssertionError(message)

//
//Задание 12. Создай свой тип исключения в отдельном файле, наследуемый от
//RuntimeException и принимающий IndexOutOfBoundsException тип в качестве аргумента.
//Напиши код, который спровоцирует выброс IndexOutOfBoundsException, перехвати его
//с помощью try-catch и в блоке catch выведи сообщение в консоль и сделай выброс
//своего типа исключения.

class MyRuntimeException(cause: IndexOutOfBoundsException) : RuntimeException(cause)

fun main() {
//    println(convert(null))
    try {
        println(convert(null))
    } catch (e: NullPointerException) {
        println("Передан неверный аргумент")
    }
//    println(print(listOf(0.0, 1.1, 2.2)))

    try {
        println(print(listOf(0.0, 1.1, 2.2)))
    } catch (e: IndexOutOfBoundsException) {
        println("Вы просите несуществующий индекс")
    }

//    println(convertToList())

    try {
        println(convertToList())
    } catch (e: ClassCastException) {
        println("Превращения не случилось")
    }

//    println(changeString("Orange"))

    try {
        println(changeString("Orange"))
    } catch (e: IllegalArgumentException) {
        println("Слишком длинная строка")
    }

//    println(convert1("Hey"))

    try {
        println(convert1("Hey"))
    } catch (e: NumberFormatException) {
        println("Преобразование не удалось")
    }

//    println(checkState(false))

    try {
        println(checkState(false))
    } catch (e: IllegalStateException) {
        println("Состояние объекта оставляет желать лучшего")

//7. OutOfMemoryError

        try {
            (0..Long.MAX_VALUE).map { Long.MAX_VALUE }
        } catch (e: OutOfMemoryError) {
            println("It is OutOfMemoryError! \uD83C\uDF89")
        }

        ////8. StackOverflowError
        fun a() {
            a()
        }

        try {
            a()
        } catch (e: StackOverflowError) {
            println("It is StackOverflowError! \uD83C\uDF89")
        }
    }

    //10.

    catchable(null)
    catchable("WTF?")
    catchable(listOf(""))
    catchable(listOf(1, 2, 3))
    catchable(listOf(1, 2, "WTF?"))
    catchable(listOf(1, 2, "3"))
    try {
        listOf("")[1]
    } catch (e: IndexOutOfBoundsException) {
        println("Произошёл IndexOutOfBoundsException")
        throw MyRuntimeException(e)
    }

    throw MyAssertionError("Алярм!!")
}
