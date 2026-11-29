package lessons.lesson22.practice

import lessons.lesson23.homework.list1
import java.io.File
import java.io.IOException
import javax.sound.midi.MetaMessage

fun main() {
//    val a: Int? = null
//    println(a as Int)

//    val b: Array<Int> = arrayOf(1, 3, 8)
//    println(b[5])

//    val c: String = "String"
//    println(c as Int)

//    val d: String = "Hey"
//    println(d.toInt())
//    println(e(12))
//    println(F(8))
//    val file = File("path/path1/path2")
//    println(file.readText())

//    val f = File("fff")
//    f.createNewFile()
//    val i = f.inputStream()
//    i.close()
//    i.read()
//    generateLargeList()
//    g()
    try {
        throw ThrowException("This is fine.")
    } catch (e: Exception) {
        println("Stalin understood and forgave you. ${e.message}")
    } finally {
        println("Goebels won't tell anyone.")
    }
}


fun e(i: Int) {
    require(i < 0) { "i must be negative" }
}

class F(arg: Int) {
    init {
        check(arg < 5) { "The class state doesn't meet the conditions specified." }
    }
}

fun generateLargeList() {
    val largeList = mutableListOf<Int>()
    while (true) {
        largeList.add(1) // Бесконечно добавляем элементы в список
    }
}

fun g() {
    g()
}

class ThrowException(message: String) : IOException(message) {
}