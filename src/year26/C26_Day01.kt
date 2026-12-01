package year26

import println
import kotlin.collections.sorted

fun main() {
    val ids = readInput26(name = "Day01").map { it.toInt() }

    val idToQuantity = mutableMapOf<Int, Int>()
    ids.forEach {
        idToQuantity[it] = idToQuantity.getOrDefault(it, 0) + 1
    }
    val sortedTop3 = idToQuantity.entries.sortedByDescending { it.value }.take(3).associate { it.key to it.value }
    sortedTop3.entries.joinToString(separator = ", ", prefix = "Top3: ") { "${it.key}: ${it.value}" }.println()
    println("Part1: ${sortedTop3.multiplyMapKeys()}")

    val sortedBot3 = idToQuantity.entries.sortedBy { it.value }.take(3).associate { it.key to it.value }
    sortedBot3.entries.joinToString(separator = ", ", prefix = "Bot3: ") { "${it.key}: ${it.value}" }.println()
    println("Part2: ${sortedBot3.multiplyMapKeys()}")
}

private fun Map<Int, Int>.multiplyMapKeys(): Long {
    var result = 1L
    entries.forEach { result *= it.key }
    return result
}
