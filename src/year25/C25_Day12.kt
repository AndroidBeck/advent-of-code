package year25

import java.io.File

fun main() {
    val lines = File("src/year25/C25_Day12.txt").readLines()

    val regions = mutableListOf<Pair<Pair<Int, Int>, IntArray>>()

    // -------- Parse input --------
    for (line in lines) {
        val trimmed = line.trim()
        if (trimmed.isEmpty()) continue
        if (!trimmed.contains("x")) continue   // skip shape definitions

        // Example: 43x41: 49 47 49 37 42 47
        val parts = trimmed.split(":")
        val sizePart = parts[0].trim()
        val countPart = parts[1].trim()

        val (wStr, hStr) = sizePart.split("x")
        val w = wStr.toInt()
        val h = hStr.toInt()

        val counts = countPart.split(" ").map { it.toInt() }.toIntArray()
        regions += (w to h) to counts
    }

    // Shape areas indexed by shape id
    val shapeArea = intArrayOf(
        7, // 0
        7, // 1
        7, // 2
        7, // 3
        5, // 4
        6  // 5
    )

    var answer = 0

    // -------- Solve --------
    for ((size, counts) in regions) {
        val (w, h) = size
        val regionArea = w * h

        var totalPresents = 0
        var requiredArea = 0

        for (i in counts.indices) {
            totalPresents += counts[i]
            requiredArea += counts[i] * shapeArea[i]
        }

        // Rule 1: area impossible
        if (requiredArea > regionArea) {
            continue
        }

        // Rule 2: guaranteed by 3x3 packing
        val blockCapacity = (w / 3) * (h / 3)
        if (totalPresents <= blockCapacity) {
            answer++
        }
        // else: impossible for this input set
    }

    println(answer)
}
