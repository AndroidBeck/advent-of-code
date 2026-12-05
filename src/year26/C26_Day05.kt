package year26

import java.lang.ProcessBuilder.Redirect.to

/**
 * Starting from 0, you could obtain the following numbers with at most three button presses
 * (where each number is followed by an example method to obtain it):
 */

fun main() {
    test()
    "Tests OK".println()

    val operations = getOperations()
    val results = mutableSetOf(0)
    repeat(3) {
        val newResults = mutableListOf<Int>()
        results.forEach {
            operations.forEach { operation ->
                newResults.add(operation(it))
            }
        }
        results.addAll(newResults)
    }
    "Part1: Sum = ${results.sum()} (results.size = ${results.size})".println()
}

private typealias Operation = (Int) -> Int

private fun pushDigit(digit: Int): Operation = { it * 10 + digit }

private fun multiplyBy(digit: Int): Operation = { it * digit }

private fun divideBy(digit: Int): Operation = { it / digit }

private fun toOctal(): Operation = { it.toString(radix = 8).toInt() }

private fun bksp(): Operation = { it / 10 }

private fun replaceAll(from: Int, to: Int): Operation = {
    var origin = it
    var result = 0
    var power = 1
    do {
        val lastDigit = origin % 10
        origin /= 10
        val replaced =  if (lastDigit == from) to else lastDigit
        result += replaced * power
        power *= 10
    } while (origin > 0)
    result
}

// [*9] [0->3] [/3] [*5] [5] [oct] [1->9] [9] [bksp]
private fun getOperations() = listOf(
    multiplyBy(9),
    replaceAll(from = 0, to = 3),
    divideBy(3),
    multiplyBy(5),
    pushDigit(5),
    toOctal(),
    replaceAll(from = 1, to = 9),
    pushDigit(9),
    bksp(),
)

private fun test() {
    val operations = getOperations()
    operations[1](999).println()
    check(operations[1](999) == 999)
}
