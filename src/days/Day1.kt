package days

class Day1(override val fileName: String) : Day {
    override fun solvePart1(): String {
        return computeCommon(true)
    }

    override fun solvePart2(): String {
        return computeCommon(false)
    }

    private fun computeCommon(chooseMostCommon: Boolean): String {
        val comparator = Comparator<Map.Entry<String, Int>> { left, right ->
            left.value.compareTo(right.value) * if (chooseMostCommon) -1 else 1
        }

        return readFile()
            .lines()
            .groupingBy { it }.eachCount()
            .entries.sortedWith(comparator).map { it.key }
            .take(3).fold(1L) { acc, value -> acc * value.toInt() }.toString()
    }
}

fun main() {
    val day1Example = Day1("day1_example.txt")
    println(day1Example.solve())

    val day1 = Day1("day1.txt")
    println(day1.solve())
}