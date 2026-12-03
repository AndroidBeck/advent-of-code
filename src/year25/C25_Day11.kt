package year25

import java.io.File
import java.math.BigInteger

fun main() {
    val br = File("src/year25/C25_Day11.txt").bufferedReader()

    // adjacency list: device -> list of outputs
    val graph = mutableMapOf<String, MutableList<String>>()

    while (true) {
        val line = br.readLine() ?: break
        val trimmed = line.trim()
        if (trimmed.isEmpty()) continue

        val parts = trimmed.split(":")
        val from = parts[0].trim()
        val outputsPart = if (parts.size > 1) parts[1].trim() else ""

        val children = if (outputsPart.isEmpty()) {
            emptyList()
        } else {
            outputsPart.split(Regex("\\s+")).filter { it.isNotEmpty() }
        }

        val list = graph.getOrPut(from) { mutableListOf() }
        list.addAll(children)
    }

    // ---------- Part 1 ----------
    val memo1 = mutableMapOf<String, BigInteger>()

    fun countPaths(from: String): BigInteger {
        memo1[from]?.let { return it }

        if (from == "out") {
            return BigInteger.ONE
        }

        val children = graph[from] ?: emptyList()
        if (children.isEmpty()) {
            memo1[from] = BigInteger.ZERO
            return BigInteger.ZERO
        }

        var total = BigInteger.ZERO
        for (child in children) {
            total = total.add(countPaths(child))
        }

        memo1[from] = total
        return total
    }

    val part1 = countPaths("you")
    println("Part 1: $part1")

    // ---------- Part 2 ----------
    // We want paths from svr to out that visit BOTH dac and fft.

    val requiredA = "dac"
    val requiredB = "fft"

    // mask bits:
    // 1 -> visited dac
    // 2 -> visited fft
    val memo2 = mutableMapOf<Pair<String, Int>, BigInteger>()

    fun countPathsWithRequired(node: String, mask: Int): BigInteger {
        // Update mask with current node, in case THIS node is dac/fft
        var newMask = mask
        if (node == requiredA) newMask = newMask or 1
        if (node == requiredB) newMask = newMask or 2

        val key = node to newMask
        memo2[key]?.let { return it }

        // If we reached the target, count this path only if we've seen both
        if (node == "out") {
            val res = if ((newMask and 1) != 0 && (newMask and 2) != 0) {
                BigInteger.ONE
            } else {
                BigInteger.ZERO
            }
            memo2[key] = res
            return res
        }

        val children = graph[node] ?: emptyList()
        if (children.isEmpty()) {
            memo2[key] = BigInteger.ZERO
            return BigInteger.ZERO
        }

        var total = BigInteger.ZERO
        for (child in children) {
            total = total.add(countPathsWithRequired(child, newMask))
        }

        memo2[key] = total
        return total
    }

    val part2 = countPathsWithRequired("svr", 0)
    println("Part 2: $part2")
}
