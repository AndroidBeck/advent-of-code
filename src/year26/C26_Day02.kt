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
    // distancesMap.entries.joinToString { "${it.key}: ${it.value}\n" }.println()

    print("\nPart2: ")
    val quantityMap = mutableMapOf<Char, Int>()
    instructions.forEach { c ->
        quantityMap[c] = quantityMap.getOrDefault(c, 0) + 1
    }

    quantityMap.entries.joinToString { "${it.key}: ${it.value}" }.println()

    var from2 = 'r'
    var maxDist = 0
    val betterPattern = "rvbgyo"
    betterPattern.forEach { c ->
        quantityMap[c]?.let {
            maxDist += calcDistance(from2, c, pattern)
            maxDist += (it - 1) * pattern.length
            from2 = c
        }
    }
    println("$maxDist")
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
