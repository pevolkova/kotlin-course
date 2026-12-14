package lessons.lesson26.homework

import java.io.File

//Задача 1
//
//Создайте текстовый файл workspace/task1/example.txt. Запишите в него строку "Hello, Kotlin!", а затем
//проверьте, существует ли файл. Реши задачу с использованием scope функции без создания переменной.

fun createWriteAndCheck() {
    with(File("workspace/task1/example.txt")) {
        this.parentFile.mkdirs()
        createNewFile()
        writeText("Hello, Kotlin!")
        if (exists()) {
            println("Файл успешно создан.")
        } else {
            println("Не удалось создать файл.")
        }
    }
}

//Задача 2
//
//Создайте директорию workspace/task2/testDir. Проверьте, является ли она директорией, и выведите её
//абсолютный путь.

fun createAndTestDirectory() {
    with(File("workspace/task2/testDir")) {
        mkdirs()
        if (isDirectory) {
            println(absolutePath)
        } else {
            println("Это не директория")
        }
    }
}

//Задача 3
//
//Создайте директорию workspace/task3/structure. Внутри директории structure создайте папку myDir с
//двумя вложенными поддиректориями subDir1 и subDir2. Проверьте, что myDir действительно содержит эти
//поддиректории. Используй scope функции для минимизации создания переменных а так же метод
//file.resolve("myDir") для создания нового объекта File путём добавления к существующему пути ещё одной
//секции. И так же для других директорий.

fun createDirAndSubDir() {
    with(File("workspace/task3/structure")) {
        mkdirs()
        resolve("myDir").apply {
            mkdirs()
            if (resolve("subDir1").apply { mkdirs() }.isDirectory &&
                resolve("subDir2").apply { mkdirs() }.isDirectory
            ) {
                println("Директория myDir содержит директории subDir1 и subDir2.")
            } else {
                println("Директория myDir не содержит директории subDir1 и subDir2 одновременно.")
            }
        }
    }
}

//Задача 4
//
//Создайте директорию workspace/task4/temp. Внутри директории temp создайте несколько вложенных файлов и
//директорий. Удалите директорию workspace/task4 со всем содержимым

fun createAndDeleteFilesAndDirs() {
    File("workspace/task4/temp").apply {
        mkdirs()
        resolve("file1.txt").writeText("Файл 1")
        resolve("dir1").apply {
            mkdirs()
            resolve("file2.txt").writeText("Файл 2")
            resolve("dir2").mkdirs()
        }
    }

    with(File("workspace/task4")) {
        deleteRecursively()
        if (exists()) {
            println("Не удалось удалить директорию workspace/task4.")
        } else {
            println("Директория workspace/task4 удалена со всем содержимым.")
        }
    }
}

//Задача 5
//
//Создайте файл workspace/task5/config/config.txt. запишите в него список параметров (в формате
//ключ=значение), а затем прочитайте файл и выведите только значения.

fun task5() {
    File("workspace/task5/config/config.txt").apply {
        parentFile.mkdirs()
        writeText(
            """
            url=https://test.example.com
            browser=chrome
            timeout=30
            language=ru
            """.trimIndent()
        )
    }.readLines().forEach { println(it.substringAfter("=")) }
}

//Задача 6
//
//Пройди по всем вложенным директориям workspace и выведи в консоль сначала пути директорий, а потом
//пути файлов

fun task6() {
    with(File("workspace")) {
        println("Директории:")
        walk().filter { it.isDirectory }.forEach { println(it.path) }
        println("Файлы:")
        walk().filter { it.isFile }.forEach { println(it.path) }
    }
}

//Задача 7
//
//Создайте директорию workspace/task7/docs. Проверь, есть ли файл с именем readme.md. Если файла нет,
//создайте его и запишите текст "This is a README file.". Проверьте текст в файле.

fun task7() {
    File("workspace/task7/docs").apply { mkdirs() }
        .resolve("readme.md")
        .apply {
            if (!exists()) {
                writeText("This is a README file.")
            }
            println(readText())
        }
}

//
//Задача 8
//
//Создайте файлы
//
//workspace/task8/data/1/4/prod/data14.mysql
//workspace/task8/data/2/3/prod/data23.mysql
//workspace/task8/data/5/2/prod/data52.mysql
//Создайте директорию workspace/task8/backup и скопируйте туда файлы из workspace/task8/data сохраняя
//структуру директорий. Для копирования используй метод copyTo. Для получения относительного пути начиная
//от data используй relativeTo от пути до файла, передавая в него путь до базовой директории (то-есть data).
//Полученный relative фрагмент можно присоединить к пути бэкапа через resolve и таким образом получить
//путь назначения копирования, например workspace/task8/backup/1/4/prod/data14.mysql сохраняя весь
//относительный путь.

fun ex8() {
    File("workspace/task8").deleteRecursively()
    listOf(
        "workspace/task8/data/1/4/prod/data14.mysql",
        "workspace/task8/data/2/3/prod/data23.mysql",
        "workspace/task8/data/5/2/prod/data52.mysql",
    ).forEach {
        File(it).apply {
            parentFile?.mkdirs()
        }.createNewFile()
    }
    val backup = File("workspace/task8/backup").also { it.mkdirs() }
    File("workspace/task8/data").apply {
        walk().filter { it.isFile }
            .forEach {
                val relative = it.relativeTo(this)
                it.copyTo(backup.resolve(relative))
            }
    }
}

fun main() {
    createWriteAndCheck()
    createAndTestDirectory()
    createDirAndSubDir()
    createAndDeleteFilesAndDirs()
    task5()
}