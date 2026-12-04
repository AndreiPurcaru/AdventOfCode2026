package days

interface Day {
    val fileName : String

    fun solve(): Pair<String, String> {
        return Pair(solvePart1(), solvePart2())
    }
    fun solvePart1(): String {
        return "NOT IMPLEMENTED"
    }
    fun solvePart2(): String {
        return "NOT IMPLEMENTED"
    }
    fun readFile(): String {
        return ClassLoader.getSystemResource("days/$fileName").readText()
    }
}