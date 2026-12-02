package cz.glubo.adventofcode.y2026.day2

import cz.glubo.adventofcode.utils.input.Input
import io.klogging.noCoLogger
import kotlinx.coroutines.flow.first

val logger = noCoLogger({}.javaClass.toString())

val day2Pattern = "roygbv"

fun day2Distance(
    a: Char,
    b: Char,
): Int {
    val wantedPos = day2Pattern.indexOf(b)
    val subPos = day2Pattern.indexOf(a)
    return when {
        wantedPos > subPos -> wantedPos - subPos
        else -> day2Pattern.length - subPos + wantedPos
    }
}

suspend fun y2026day2part1(input: Input): Long {
    logger.info("year 2026 day 2 part 1")
    val program = input.lineFlow().first()
    var currentPosition = 0

    fun moveTo(char: Char) {
        val subPos = currentPosition % day2Pattern.length
        val currentChar = day2Pattern[subPos]

        currentPosition += day2Distance(currentChar, char)
    }

    program.forEach { char -> moveTo(char) }

    return currentPosition.toLong()
}

suspend fun y2026day2part2(input: Input): Long {
    logger.info("year 2026 day 2 part 2")
    val map = mutableMapOf<Char, Int>()
    val program = input.lineFlow().first()
    program.forEach { char ->
        map.compute(char) { _, acc ->
            (acc ?: 0) + 1
        }
    }

    var currentChar = 'r'
    var length = 0L

    while (map.isNotEmpty()) {
        when {
            map.containsKey(currentChar) -> {
                val count = map.remove(currentChar)!!
                length += count * day2Pattern.length
                logger.info {
                    "Removing $count '$currentChar', length = $length"
                }
            }

            else -> {
                val availableKeys = map.keys
                val bestNextKey =
                    availableKeys.maxBy {
                        day2Distance(currentChar, it)
                    }
                val offset = day2Distance(currentChar, bestNextKey)
                currentChar = bestNextKey
                val count = map.remove(currentChar)!!
                length += offset + (count - 1) * day2Pattern.length
                logger.info {
                    "Removing $count '$currentChar', length = $length"
                }
            }
        }
    }

    return length
}
