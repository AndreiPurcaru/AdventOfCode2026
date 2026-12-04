package days

import days.Day3.ForestElement.TREE

class Day3(override val fileName: String) : Day {

    override fun solvePart1(): String {
        val matrix = readFile().lines().map { line -> line.map { ForestElement.fromChar(it) } }
        return matrix.withIndex().sumOf { (rowIndex, row) ->
            row.withIndex().sumOf { (colIndex, element) ->
                if (element == TREE) {
                    val h = findSquares(Coordinate(rowIndex, colIndex), matrix)
                    h
                } else {
                    0
                }
            }
        }.toString()
    }

    private fun findSquares(currentCoordinate: Coordinate, matrix: List<List<ForestElement>>): Int {
        val (row, col) = currentCoordinate
        val maxOffset = matrix.lastIndex - maxOf(row, col)

        fun allTreesAt(offset: Int): Boolean =
            matrix[row][col + offset] == TREE &&
            matrix[row + offset][col] == TREE &&
            matrix[row + offset][col + offset] == TREE

        return (1..maxOffset).count(::allTreesAt)
    }

    private enum class ForestElement {
        TREE,
        GROUND;

        companion object {
            fun fromChar(code: Char): ForestElement =
                when (code) {
                    '#' -> TREE
                    '.' -> GROUND
                    else -> throw IllegalArgumentException("Unknown element in forest: $code")
                }

        }
    }

    private data class Coordinate(val row: Int, val col: Int)

    override fun solvePart2(): String {

        return ""
    }

}

fun main() {
    val dayExample = Day3("day3_example.txt")
    println(dayExample.solvePart1())
    println(dayExample.solvePart2())

    val day = Day3("day3.txt")
    println(day.solvePart1())
    println(day.solvePart2())
}