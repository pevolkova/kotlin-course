package lessons.lesson23.homework

import lessons.lesson03.homework.numberParticipants
import java.util.Map.entry

//1. Создай функцию, которая принимает список чисел и возвращает среднее
//арифметическое всех чётных чисел этого списка. С помощью require проверь, что
//список не пустой.

fun average(listForAverage: List<Int>): Double {
    require(listForAverage.isNotEmpty())
    return listForAverage.filter { it % 2 == 0 }
        .average()
}

//1) Создай аналогичную анонимную функцию.

//val average = fun(listForAverage: List<Int>): Double {
//    require(listForAverage.isNotEmpty())
//    return listForAverage.filter { it % 2 == 0 }.average()
//}

//2) Создай аналогичное лямбда выражение с указанием типа.

//val average: (List<Int>) -> Double = { listForAverage ->
//    require(listForAverage.isNotEmpty())
//    listForAverage.filter { it % 2 == 0 }.average()
//}

//3) Создай лямбда выражение без указания типа.

val average = { listForAverage: List<Int> ->
    require(listForAverage.isNotEmpty())
    listForAverage.filter { it % 2 == 0 }.average()
}

//4) Проверь, что лямбда выражение работает правильно с помощью нескольких наборов
//данных (в том числе пустого).

//2. Создай функцию, которая принимает большое число и возвращает сумму цифр
//этого числа. Сделай проверку, что входящее число больше нуля. Подсказка: для
//парсинга символа в число можно использовать функцию digitToInt()

fun sumBig(numberLong: Long): Int {
    return if (numberLong > 0) {
        var result = 0
        numberLong
            .toString()
            .forEach { ch ->
                result += ch.digitToInt()
            }
        result
    } else {
        println("Введенное число меньше или равно 0.")
        0
    }
}

//1) Создай аналогичную анонимную функцию.

//val sumBig = fun(numberLong: Long): Int {
//    return if (numberLong > 0) {
//        var result = 0
//        numberLong
//            .toString()
//            .forEach { ch ->
//                result += ch.digitToInt()
//            }
//        result
//    } else {
//        println("Введенное число меньше или равно 0.")
//        0
//    }
//}

//2) Создай аналогичное лямбда выражение с указанием типа.

//val sumBig: (numberLong: Long) -> Int = {
//    if (it > 0) {
//        var result = 0
//        it
//            .toString()
//            .forEach { ch ->
//                result += ch.digitToInt()
//            }
//        result
//    } else {
//        println("Введенное число меньше или равно 0.")
//        0
//    }
//}

//3) Создай лямбда выражение без указания типа.

val sumBig1 = { it: Long ->
    if (it > 0) {
        var result = 0
        it
            .toString()
            .forEach { ch ->
                result += ch.digitToInt()
            }
        result
    } else {
        println("Введенное число меньше или равно 0.")
        0
    }
}

//4) Проверь, что лямбда выражение работает правильно с помощью нескольких
//наборов данных.

//3. Создай функцию-расширение списка чисел, которая будет возвращать множество
//дубликатов чисел (встречающихся в списке более одного раза).

fun List<Int>.repeated(): Set<Int> {
    val map = mutableMapOf<Int, Int>()
    this.forEach {
        if (map.containsValue(it)) {
            map[it] = it + 1
        } else {
            map[it] = it
        }
    }
    return map.filter { it.key != it.value }.values.map { it - 1 }.toSet()
}

//1) Создай аналогичную анонимную функцию.

val list = fun List<Int>.(): Set<Int> {
    val map = mutableMapOf<Int, Int>()
    this.forEach {
        if (map.containsValue(it)) {
            map[it] = it + 1
        } else {
            map[it] = it
        }
    }
    return map.filter { it.key != it.value }.values.map { it - 1 }.toSet()
}

//2) Создай аналогичное лямбда выражение с указанием типа.

val list1: List<Int>.() -> Set<Int> = {
    val map = mutableMapOf<Int, Int>()
    this.forEach {
        if (map.containsValue(it)) {
            map[it] = it + 1
        } else {
            map[it] = it
        }
    }
    map.filter { it.key != it.value }.values.map { it - 1 }.toSet()
}

//3) Проверь, что лямбда выражение работает правильно с помощью нескольких наборов
//данных.

fun main() {
    println(average(listOf(1, 7, 25, 0)))
//    println(average(listOf()))
    println(average(listOf(890, 6, 432, 1, 576, 34, 58)))
    println(sumBig(1039474565657686867L))
    println(sumBig(-584736352L))
    println(sumBig1(1039474565657686867L))
    println(sumBig1(-584736352L))
    println(listOf(1, 3, 5, 3, 9, 5, 0, 9, 11).repeated())
    println(listOf(1, 3, 5, 3, 9, 5, 0, 9, 11).list())
    println(listOf(1, 3, 5, 3, 9, 5, 0, 9, 11).list1())
    println(listOf(1, 3, 5, 9, 0, 11).repeated())
    println(listOf(1, 3, 5, 9, 0, 11).list())
    println(listOf(1, 3, 5, 9, 0, 11).list1())
}