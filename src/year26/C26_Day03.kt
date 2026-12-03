package year26

import year24.Coordinate
import year24.getValueIn
import year24.inBorders
import year24.plus
import kotlin.math.min

fun main() {
    val matrix = readInput26("Day03")

    "Part1 (calculate squares): ${calcSquares(matrix)}".println()

    "Checks".println()
    runTests()
    "Part2 (calculate rotated squares): ${calcSquaresWithRotation(matrix)}".println()
}

private fun Char.isTree() = this =='#'

private fun calcSquares(matrix: List<String>): Int {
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
    return squaresNum
}

internal fun calcSquaresWithRotation(matrix: List<String>): Int {
    var squaresNum = 0
    val lastIndex = matrix.size - 1
    matrix.forEachIndexed { i, line ->
        line.forEachIndexed { j, point ->
            if (point.isTree() && i != lastIndex && j != lastIndex) {
                for (lengthToRight in 1..lastIndex - j) {
                    val topLeft = Coordinate(j, i)
                    var lengthToBottom = 0
                    while (lengthToBottom <= lastIndex - i) {
                        val topRight = topLeft.plus(Coordinate(lengthToRight, lengthToBottom))
                        val botRight = topLeft.plus(Coordinate(lengthToRight - lengthToBottom, lengthToRight + lengthToBottom))
                        val botLeft = topLeft.plus(Coordinate(-lengthToBottom , lengthToRight))

                        if (
                            !topRight.inBorders(matrix.lastIndex, matrix.lastIndex, 0,0) ||
                            !botRight.inBorders(matrix.lastIndex, matrix.lastIndex, 0,0) ||
                            !botLeft.inBorders(matrix.lastIndex, matrix.lastIndex, 0,0)
                        ) break

                        if (topRight.getValueIn(matrix).isTree() && botRight.getValueIn(matrix).isTree() && botLeft.getValueIn(matrix).isTree()) {
                            squaresNum++
                        }
                        lengthToBottom++
                    }
                }
            }
        }
    }
    return squaresNum
}

fun runTests() {
    val sq1 = calcSquaresWithRotation(
        matrix = """
                #...#
                .....
                .....
                .....
                #...#
            """.trimIndent().lines()
    )
    "Squares in 1st test: $sq1".println()
    check(sq1 == 1)

    val sq2 = calcSquaresWithRotation(
        matrix = """
                .#...
                ....#
                .....
                #....
                ...#.
            """.trimIndent().lines()
    )
    "Squares in 2nd test: $sq2".println()
    check( sq2 == 1)

    val sq3 = calcSquaresWithRotation(
        matrix = """
                ..#..
                .....
                #...#
                .....
                ..#..
            """.trimIndent().lines()
    )
    "Squares in 3d test: $sq3".println()
    check(sq3 == 1)

    val sq4 = calcSquaresWithRotation(
        matrix = """
                ....#..
                .......
                #......
                .......
                ......#
                .......
                ..#....
            """.trimIndent().lines()
    )
    "Squares in 4th test: $sq4".println()
    check(sq4 == 1)

    val sq5 = calcSquaresWithRotation(
        matrix = """
                #######
                #######
                #######
                #######
                #######
                #######
                #######
            """.trimIndent().lines()
    )
    "Squares in 5th test: $sq5".println()
    check(sq5 == 196)
}
