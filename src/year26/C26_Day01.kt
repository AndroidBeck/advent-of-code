package year26

import println

fun main() {
    val ids = readInput26(name = "Day01").map { it.toInt() }

    val idToQuantity = mutableMapOf<Int, Int>()
    ids.forEach {
        idToQuantity[it] = idToQuantity.getOrDefault(it, 0) + 1
    }
    val sortedTop3 = idToQuantity.entries.sortedByDescending { it.value }.take(3).associate { it.key to it.value }
    sortedTop3.entries.joinToString(separator = ", ", prefix = "Top3: ") { "${it.key}: ${it.value}" }.println()

    var part1Result: Long = 1
    sortedTop3.entries.forEach {
        part1Result *= it.key
    }
    println("Part1: $part1Result")
}

