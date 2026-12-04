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
    "instr = $instruction, end = $end".println()
    var i = 0
    val currInstr = instruction.toCharArray()
    end.forEach { c ->
        if (c == '?') {
        /* Ok */
            "c==? - continue".println()
        }
        else if (currInstr[i] == '?') {
            "i=$i, currInstr=${currInstr.joinToString("")}}, c = $c. ok, continue".println()

            currInstr[i] = c
        } else if (currInstr[i] != c) {
            "i=$i. currInstr=${currInstr.joinToString("")}}, c = $c. return false".println()
            return false
        }
        if (i < currInstr.size - 1) i++ else i = 0
        "i became $i".println()
    }
    return true
}
