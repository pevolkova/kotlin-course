package lessons.lesson27.practice

//Задание 1

//Создать Enum, который перечисляет времена года.
//Добавить в него аргумент, который сохраняет первый месяц для времени
//года.
//Добавить признак “isVariableDuration” для времени года с изменяемой
//длительностью.
//Добавить метод, который выводит информацию о времени года.
//Добавить "статический" метод через companion object, который позволит
//определить время года по номеру первого месяца и вернуть соответствующий
//enum.

enum class Seasons(
    val firstMonthSeason: Int,
    val isVariableDuration: Boolean
) {
    WINTER(12, isVariableDuration = true),
    SPRING(3, isVariableDuration = false),
    SUMMER(6, isVariableDuration = false),
    AUTUMN(9, isVariableDuration = false);

    fun printInfo() {
        if (isVariableDuration) {
            println(
                "Время года \"$name\" начинается с $firstMonthSeason месяца," +
                        " и его длительность изменяется."
            )
        } else {
            println(
                "Время года \"$name\" начинается с $firstMonthSeason месяца," +
                        " и его длительность не изменяется."
            )
        }
    }

    companion object {
        fun getSeasonByFirstMonthNum(monthNum: Int): Seasons {
            return entries.firstOrNull { it.firstMonthSeason == monthNum }
                ?: throw IllegalArgumentException ("Времени года, начинающегося на" +
                        " $monthNum месяц, не существует.")
        }
    }
}

//Задание 2
//
//Создать интерфейс HasValue со строковым полем value.
//Создать интерфейс HasAction с методом action который ничего не
//принимает и не возвращает.
//Создать Enum с перечислением типов бытовой техники.
//Имплементировать HasValue с человекочитаемыми названиями.
//Имплементировать HasAction с индивидуальным действием для части
//констант.
//Имплементировать HasAction с обобщённым действием "по умолчанию".
//
//Задание 3
//
//Создать функцию, которая принимает Enum с временами года.
//
//В зависимости от переданного времени года, вывести в консоль
//информацию о смене погоды (холодно, теплеет, тепло, холодает)
//
//Задание 4
//
//Написать функцию, которая будет выбирать тип кофе по признаку
//дешевле-дороже и по наличию молока.

fun main() {
    Seasons.SUMMER.printInfo()
    Seasons.WINTER.printInfo()

    val randomName = Seasons.entries.random().name

    Seasons.valueOf(randomName).printInfo()
//    println(Seasons.getSeasonByFirstMonthNum(8))
}