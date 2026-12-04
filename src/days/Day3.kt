package days

import days.Day3.ForestElement.TREE
import kotlin.math.min

class Day3(override val fileName: String) : Day {

    override fun solvePart1(): String = countSquares(::findSquares).toString()

    override fun solvePart2(): String = countSquares(::findSquares2).toString()

    private fun countSquares(findAt: (Coordinate, List<List<ForestElement>>) -> Int): Int {
        val matrix = readFile().lines().map { line -> line.map { ForestElement.fromChar(it) } }
        return matrix.withIndex().sumOf { (rowIndex, row) ->
            row.withIndex().sumOf { (colIndex, element) ->
                if (element == TREE) {
                    findAt(Coordinate(rowIndex, colIndex), matrix)
                } else {
                    0
                }
            }
        }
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

    private fun findSquares2(currentCoordinate: Coordinate, matrix: List<List<ForestElement>>): Int {
        val (row, col) = currentCoordinate
        val maxColOffset = matrix.lastIndex - maxOf(row, col)

        fun allTreesAt(rowOffset: Int, colOffset: Int): Boolean =
            matrix[row + rowOffset][col + colOffset] == TREE &&
            matrix[row + rowOffset + colOffset][col + colOffset - rowOffset] == TREE &&
            matrix[row + colOffset][col - rowOffset] == TREE

        return (1..maxColOffset).sumOf { colOffset ->
            val maxRowOffset = min(matrix.lastIndex - row - colOffset, col)
            (0..maxRowOffset).count { rowOffset -> allTreesAt(rowOffset, colOffset) }
        }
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
}

fun main() {
    val dayExample = Day3("day3_example.txt")
    println(dayExample.solvePart1())
    println(dayExample.solvePart2())

    val day = Day3("day3.txt")
    println(day.solvePart1())
    println(day.solvePart2())
}