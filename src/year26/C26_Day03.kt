package year26

import kotlin.math.min

fun main() {
    val matrix = readInput26("Day03")

    var squaresNum = 0
    val lastIndex = matrix.size - 1
    matrix.forEachIndexed { i, line ->
        line.forEachIndexed { j, c ->
            if (c.isTree() && i != lastIndex && j != lastIndex) {
                val maxCheckIndex = min(lastIndex - i, lastIndex - j)
                for (k in 1..maxCheckIndex) {
                    if (matrix[i+k][j].isTree() && matrix[i][j+k].isTree() && matrix[i+k][j+k].isTree()) {
                        squaresNum++
                    }
                }
            }
        }
    }
    "Part1 (calculate squares): $squaresNum".println()
}

private fun Char.isTree() = this =='#'
