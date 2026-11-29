package lessons.lesson23.practice//package lessons.lesson23.practice
//
//Трансформацию функции в лямбда выражение
//
//1. Создай функцию, которая не принимает аргументов и печатает приветственное сообщение.
//Трансформируй

fun greet() {
    println("Hi!")
}

//в анонимную функцию

val greet1 = fun() {
    println("Hi!")
}

//в лямбда выражение с указанием типа

val greet2: () -> Unit = {
    println("Hi!")
}

//в краткое лямбда выражение

val greet3 = {
    println("Hi!")
} // аргументов нет в скобках, тк ничего ф-ция не принимает и не возвращает

//2. Создай функцию, которая принимает строку и возвращает его длину.

fun getLength(a: String): Int {
    return a.length
}

//Трансформируй
//в анонимную функцию

val getLength1 = fun(a: String): Int {
    return a.length
}

//в лямбда выражение с указанием типа

val getLength2: (String) -> Int = {
    it.length // потому что арг 1, если бы нет, то a -> a.length
}

//в краткое лямбда выражение

val getLength3 = { a: String ->
    a.length
}

//3. Создай функцию-расширение класса String, которая принимает число и символ
//и возвращает true если строка короче этого числа и содержит переданный символ.

fun String.isShorterAndContains(longer: Int, contained: Char): Boolean {
    return this.length < longer && contained in this
}

//Трансформируй в анонимную функцию, потом в лямбду с типом

val isShorterAndContains = fun String.(longer: Int, contained: Char): Boolean {
    return this.length < longer && contained in this
}

val isShorterAndContains1: String.(longer: Int, contained: Char) -> Boolean = { longer, contained ->
    this.length < longer && contained in this
}

fun main() {
    println("Hello".isShorterAndContains1(9, 'H'))
}

//4. Создай функцию-расширение дженерика, которая принимает дженерик и выводит его
//на печать. Попробуй трансформировать в анонимную функцию

fun <A> A.printA(generic: A) {
    println(generic)
}

//val printA1 = fun <A> A.(generic: A) {
//    println(generic)
//} а тут Котлин закончился :) С дженериками анонимные ф-ции не работают.

