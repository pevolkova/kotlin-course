package lessons.lesson24.homework

// 1
fun ex1(arg: Boolean, fnc: (String) -> Unit): Int {
    return 0
}

// 2
fun Int.ex2(fnc: Int.(String) -> List<String>): List<String> {
    return fnc("")
}

// 3
fun <T, R> T.ex3(fnc: T.() -> R): R {
    return fnc()
}

// 4
fun ex4(arg: String): () -> String {
    return { arg }
}

// 5
fun <U> U.ex5(): (String) -> U {
    return { this }
}

// 6
fun String.colorizeWords(fnc: (String) -> String) {
    val result = split(" ").joinToString(" ") { fnc(it) }
    println(result)
}

fun main() {
    val colors = listOf(Colors.RED, Colors.BLUE, Colors.GREEN, Colors.PURPLE, Colors.YELLOW, Colors.CYAN)

    val text =
        "Напиши функцию colorizeWords которая печатает слова из длинного предложения разбитого по пробелу разным цветом. Правило подбора цвета для каждого слова нужно передавать в виде функции, которая принимает слово и возвращает это же слово но уже \"в цвете\" через функцию colorize."

    // Цвет по характеристикам слова
    val byFeaturesRule = { word: String ->
        val color = when {
            word.firstOrNull()?.isUpperCase() == true -> Colors.YELLOW
            word.length < 3 -> Colors.BLUE
            word.length > 6 -> Colors.GREEN
            word.length % 2 == 0 -> Colors.RED
            else -> Colors.PURPLE
        }
        word.colorize(color)
    }

    // Цвета по кругу
    var circleIndex = 0
    val circleRule = { word: String ->
        if (circleIndex >= colors.size) circleIndex = 0
        word.colorize(colors[circleIndex++])
    }

    // Цвета туда-обратно, счётчиком управляет функция в изменяемой переменной
    var pingPongIndex = 0
    var counterFunction: () -> Unit = { pingPongIndex++ }
    val pingPongRule = { word: String ->
        val color = colors[pingPongIndex]
        if (pingPongIndex == colors.size - 1) counterFunction = { pingPongIndex-- }
        if (pingPongIndex == 0) counterFunction = { pingPongIndex++ }
        counterFunction()
        word.colorize(color)
    }

    text.colorizeWords(byFeaturesRule)
    text.colorizeWords(circleRule)
    text.colorizeWords(pingPongRule)
}

object Colors {
    const val RESET = "\u001B[0m"
    const val RED = "\u001B[31m"
    const val GREEN = "\u001B[32m"
    const val YELLOW = "\u001B[33m"
    const val BLUE = "\u001B[34m"
    const val PURPLE = "\u001B[35m"
    const val CYAN = "\u001B[36m"
    const val WHITE = "\u001B[37m"
}

fun String.colorize(color: String): String {
    return "$color$this${Colors.RESET}"
}