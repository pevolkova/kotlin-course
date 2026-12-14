package lessons.lesson27.homework

import lessons.lesson27.homework.RealEstateType.entries

//Задание 1
//Создай Enum со статусами прохождения теста (passed, broken, failed).

enum class TestStatus {
    PASSED,
    BROKEN,
    FAILED,
}

//Создай Enum с типами жилой недвижимости для сайта аренды, включая
//человекопонятные названия этих типов.

enum class RealEstateType(val readableName: String) {
    FLAT3BR("Четырехкомнатная квартира"),
    FLAT2BRBALC("Трехкомнатная квартира с балконом"),
    SDHOUSE2BR("Таунхаус с тремя комнатами"),
    ROOMWOWNBTHRHS("Комната в доме с собственной ванной"),
    ROOMWOWNBTHRFLAT("Комната в квартире с собственной ванной");

    companion object {
        fun printRealEstateTypes() {
            entries.sortedBy { it.name.length }.forEach { println(it.readableName) }
        }
    }
}

//fun printRealEstateTypes() {
//    RealEstateType.entries.sortedBy { it.name.length }.forEach { println(it.readableName) }
//}

//Создай Enum с планетами солнечной системы, включая расстояние до солнца в
//астрономических единицах и вес планеты.

enum class SolarSystemPlanet(
    val distanceToSun: Double,
    val planetMass: Double
) {
    MERCURY(0.39, 3.30e23),
    VENUS(0.72, 4.87e24),
    EARTH(1.0, 5.97e24),
    MARS(1.52, 6.42e23),
    JUPITER(5.20, 1.90e27),
    SATURN(9.58, 5.68e26),
    URANUS(19.2, 8.68e25),
    NEPTUNE(30.05, 1.02e26);
}

//Задание 2
//Создай функцию, которая выводит на печать человекочитаемые названия типов
//недвижимости в порядке возрастания длины названия enum.


//Задание 3
//Создай функцию, которая принимает лямбду без аргументов и возвращаемого значения
//и возвращает Enum со статусом прохождения теста в зависимости от того как
//выполнится принятая лямбда:
//
//если без исключений - PASSED
//если будет AssertionError - FAILED
//прочие исключения  - BROKEN

fun runTest(test: () -> Unit): TestStatus {
    return try {
        test()
        TestStatus.PASSED
    } catch (e: AssertionError) {
        TestStatus.FAILED
    } catch (e: Throwable) {
        TestStatus.BROKEN
    }
}

//Задание 4
//Создай функцию, которая принимает лямбду и возвращает enum планеты. Лямбда
//должна принимать планету и возвращать булево значение. Лямбда здесь выступает
//в качестве фильтра, который должен отфильтровать список всех планет по
//какому-либо признаку (расстояние или вес). Вернуть нужно первый элемент из
//отфильтрованного списка или выкинуть исключение если список пустой.

fun findPlanet(filter: (SolarSystemPlanet) -> Boolean): SolarSystemPlanet {
    return SolarSystemPlanet.entries.filter(filter).first()
}

fun main() {
    RealEstateType.printRealEstateTypes()
    println(runTest { })
    println(runTest { throw AssertionError() })
    println(runTest { throw IllegalStateException() })
    println(findPlanet { it.distanceToSun > 5.0 })
    println(findPlanet { it.planetMass < 1.0e24 })
    try {
        findPlanet { it.distanceToSun > 100.0 }
    } catch (e: NoSuchElementException) {
        println("Планета не найдена")
    }
}