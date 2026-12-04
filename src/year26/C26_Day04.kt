package year26

fun main() {
    val barcodes = readInput26("Day04")

    check(isInstrMatchesCode("?y?", "??gb?")) { "Filed test1 check" }
    check(isInstrMatchesCode("bvg", "bvgbvg")) { "Filed test2 check" }
    check(findMinInstructions("?b?") == 1) { "Filed test3 check" }

    var totalInstr = 0
    barcodes.forEach {
        totalInstr += findMinInstructions(it)
    }
    "Part1: $totalInstr".println()

    val barcode = barcodes.joinToString("")
    "Part2 (single barcode): ${findMinInstructions(barcode)}".println()

}

private fun findMinInstructions(code: String): Int {
    var i = 1
    while (i < code.length) {
        val substr = code.substring(0, i)
        val end = code.substring(startIndex = i)
        if (isInstrMatchesCode(substr, end)) return i
        i++
    }
    return code.length
}

private fun isInstrMatchesCode(instruction: String, end: String): Boolean {
    // "instr = $instruction, end = $end".println()
    var i = 0
    val currInstr = instruction.toCharArray()
    end.forEach { c ->
        if (c == '?') { /* Ok */ }
        else if (currInstr[i] == '?') {
            currInstr[i] = c
        } else if (currInstr[i] != c) {
            return false
        }
        if (i < currInstr.size - 1) i++ else i = 0
    }
    return true
}
