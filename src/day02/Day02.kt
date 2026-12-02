package day02

import util.readInput

fun main() {
    val input = readInput(2)
    val pattern = "roygbv"
    val sequence = { generateSequence { pattern }.flatMap { it.toList() }.withIndex().drop(1) }
    val answer1 = distance(input, sequence())
    println(answer1)
    val magicPattern = "rvbgyo"
    val sortedInput = input.asSequence().sortedBy { magicPattern.indexOf(it) }
        .joinToString("")
    val answer2 = distance(sortedInput, sequence())
    println(answer2)
}

private fun distance(
    input: String,
    sequence: Sequence<IndexedValue<Char>>
): Int = input.fold(sequence) { sequence, c ->
    sequence.dropWhile { it.value != c }.dropWhile { it.value == c }
}.first().index - 1
