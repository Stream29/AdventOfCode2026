package day01

import util.readInput


fun main() {
  val input = readInput(1).lineSequence().map { it.toInt() }.toList()
  val eachCount = input.groupingBy { it }.eachCount().toList()
  val [a, b, c] = eachCount.sortedByDescending { it.second }.map { it.first }
  val answer1 = a * b * c
  println(answer1)
  val [x, y, z] = eachCount.sortedBy { it.second }.map { it.first }
  val answer2 = x * y * z
  println(answer2)
}
