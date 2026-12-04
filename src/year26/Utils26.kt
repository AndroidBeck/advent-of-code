package year26

import kotlin.io.path.Path
import kotlin.io.path.readText

/**
 * Reads lines from the given input txt file.
 */
fun readInput26(name: String) = Path("src/year26/C26_$name.txt").readText().trim().lines()

fun readText26(name: String) = Path("src/year26/C26_$name.txt").readText().trim()

/**
 * The cleaner shorthand for printing output.
 */
fun Any?.println() = println(this)

// red (r), orange (o), yellow (y), green (g), blue (b), and violet (v)
internal enum class Color(var char: Char) {
    RED('r'),
    ORANGE('o'),
    YELLOW('y'),
    GREEN('g'),
    BLUE('b'),
    VIOLET('v'),
    UNKNOWN('?'),
}
