package cz.glubo.adventofcode.y2026.day4

import cz.glubo.adventofcode.utils.input.Input
import io.klogging.noCoLogger
import kotlinx.coroutines.flow.fold

val logger = noCoLogger({}.javaClass.toString())

suspend fun y2026day4part1(input: Input): Long {
    logger.info("year 2026 day 4 part 1")
    return input.lineFlow().fold(0L) { acc, line ->
        acc + shortestInstructions(line)
    }
}

suspend fun y2026day4part2(input: Input): Long {
    logger.info("year 2026 day 4 part 2")
    return input
        .lineFlow()
        .fold("") { acc, line ->
            acc + line
        }.let { line ->
            shortestInstructions(line)
        }
}

enum class Color(
    val char: Char,
) {
    RED('r'),
    ORANGE('o'),
    YELLOW('y'),
    GREEN('g'),
    BLUE('b'),
    VIOLET('v'),
}

data class ColorPosition(
    val index: Int,
    val color: Color,
)

fun shortestInstructions(line: String): Long {
    val length = line.length
    val positions = parsePositions(line)

    (1..length).forEach { solutionLength ->
        if (doesSolutionExist(positions, solutionLength)) {
            return solutionLength.toLong()
        }
    }

    error("solution not found")
}

private fun parsePositions(line: String): List<ColorPosition> =
    line.mapIndexedNotNull { index, ch ->
        val color =
            Color.entries.firstOrNull {
                it.char == ch
            }
        when {
            ch == '?' -> null
            color != null -> ColorPosition(index, color)
            else -> error("Unexpected char $ch")
        }
    }

private fun doesSolutionExist(
    positions: List<ColorPosition>,
    solutionLength: Int,
): Boolean {
    val foundColors = mutableMapOf<Int, Color>()
    positions.forEach { pos ->
        val currentPosition = pos.index % solutionLength
        when {
            foundColors[currentPosition] == null -> {
                foundColors[currentPosition] = pos.color
            }

            foundColors[currentPosition] != pos.color -> {
                return false
            }
        }
    }
    return true
}
