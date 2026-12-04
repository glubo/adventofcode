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

enum class Color(
    val char: Char,
) {
    red('r'),
    orange('o'),
    yellow('y'),
    green('g'),
    blue('b'),
    violet('v'),
}

fun shortestInstructions(line: String): Long {
    val length = line.length
    val givenList =
        line.mapIndexedNotNull { index, ch ->
            val color =
                Color.entries.firstOrNull {
                    it.char == ch
                }
            when {
                ch == '?' -> null
                color != null -> Pair(index, color)
                else -> error("Unexpected char $ch")
            }
        }

    (1..length).forEach { solutionLength ->
        val solution = mutableMapOf<Int, Color>()
        val exists =
            givenList.none { given ->
                val currentPosition = given.first % solutionLength
                when {
                    solution[currentPosition] == null -> {
                        solution[currentPosition] = given.second
                    }

                    solution[currentPosition] != given.second -> {
                        return@none true
                    }

                    else -> {}
                }
                false
            }
        if (exists) {
            return solutionLength.toLong()
        }
    }

    error("solution not found")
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
