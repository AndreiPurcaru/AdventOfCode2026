package days

import java.util.SortedSet
import kotlin.collections.eachCount

class Day2(override val fileName: String) : Day {
    companion object {
        const val PATTERN = "roygbv"
    }

    override fun solvePart1(): String {
        val program = readFile().lines()[0]

        return program.fold(ColorPositionToResult(0, 0)) { acc, ch ->
            val currentColor = Color.fromChar(PATTERN[acc.colorPosition])
            val nextColor = Color.fromChar(ch)

            val stepsToNextColor = currentColor.stepsTo(nextColor)
            val normalizedStepsToNextColor = if (stepsToNextColor <= 0) stepsToNextColor + PATTERN.length else stepsToNextColor

            ColorPositionToResult((acc.colorPosition + stepsToNextColor) % Color.entries.size,acc.result + normalizedStepsToNextColor)
        }.result.toString()
    }
    data class ColorPositionToResult(val colorPosition: Int, val result: Int)

    override fun solvePart2(): String {
        val program = readFile().lines()[0]

        val colors = Color.entries
        val byColor: Map<Color, SortedSet<Color>> = colors.associateWith { current ->
            colors
                .toSortedSet(compareByDescending<Color> {
                    val stepsTo = current.stepsTo(it)
                    if (stepsTo == 0 ) colors.size else stepsTo
                })
        }

        val counts = program.map { Color.fromChar(it) }.groupingBy { it }.eachCount().toMutableMap()
        var currentPos = 0
        var result = 0


        for (i in program.indices) {
            val currentColor = Color.entries[currentPos]
            val availableColors = counts.filter { it.value > 0 }.map { it.key }.toSet()

            val nextColor = byColor[currentColor]!!.intersect(availableColors).first() as Color
            val stepsToNext = currentColor.stepsTo(nextColor)
            val boundStepsToNext = if (stepsToNext == 0) Color.entries.size else stepsToNext

            result += boundStepsToNext

            counts[nextColor] = counts[nextColor]!! - 1
            currentPos = (currentPos + stepsToNext) % Color.entries.size
        }

        return result.toString()
    }

    enum class Color(val code: Char) {
        RED('r'),
        ORANGE('o'),
        YELLOW('y'),
        GREEN('g'),
        BLUE('b'),
        VIOLET('v');

        fun stepsTo(other: Color): Int =
            (other.ordinal - ordinal + entries.size) % entries.size

        companion object {
            fun fromChar(code: Char): Color =
                entries.firstOrNull { it.code == code }
                    ?: throw IllegalArgumentException("Unknown color: $code")
        }
    }

}

fun main() {
    val dayExample = Day2("day2_example.txt")
    println(dayExample.solvePart1())
    println(dayExample.solvePart2())

    val day = Day2("day2.txt")
    println(day.solvePart1())
    println(day.solvePart2())
}