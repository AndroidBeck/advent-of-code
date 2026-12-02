package year26

import println

fun main() {
    val instructions = readInput26(name = "Day02").first().toCharArray()
    // instructions.size.println()

    val pattern = "roygbv"
    var from = 'r'
    var totalDist = 0
    val distancesMap = mutableMapOf<String, Int>()

    check(calcDistance('b', 'g', pattern) == 5) { "Error in calculation!" }

    instructions.forEach { to ->
        val dist = distancesMap.getOrPut(key = "$from$to", defaultValue = { calcDistance(from, to, pattern) })
        totalDist += dist
        from = to
    }
    println("\nPart1: $totalDist")
    // distancesMap.entries.joinToString { "${it.key}: ${it.value}" }.println()

}

private fun calcDistance(from: Char, to: Char, pattern: String): Int {
    val fromIndex = pattern.indexOf(from)
    val toIndex = pattern.indexOf(to)
    val dist = if (fromIndex < toIndex) toIndex - fromIndex else pattern.length - fromIndex + toIndex
    // "fromI = $fromIndex, toI = $toIndex length = ${pattern.length}".println()
    return dist
}

// red (r), orange (o), yellow (y), green (g), blue (b), and violet (v)
internal enum class Color(var char: Char) {
    RED('r'),
    ORANGE('o'),
    YELLOW('y'),
    GREEN('g'),
    BLUE('b'),
    VIOLET('v'),
}
