package util

import java.io.File

fun readInput(day: Int): String {
    return File("src/day${if (day < 10) "0$day" else "$day"}/input.txt").readText()
}
