package cz.glubo.adventofcode.y2026.day1

import cz.glubo.adventofcode.utils.input.Input
import io.klogging.noCoLogger

val logger = noCoLogger({}.javaClass.toString())

suspend fun y2026day1part1(input: Input): Long {
    logger.info("year 2026 day 1 part 1")
    /** ID => count */
    val hashMap = mutableMapOf<Int, Int>()
    input.lineFlow().collect { line ->
        val current = line.toInt()
        hashMap.compute(current) { _, count ->
            (count ?: 0) + 1
        }
    }

    return hashMap.entries
        .sortedByDescending { it.value }
        .take(3)
        .also { logger.info { it } }
        .fold(1L) { acc, entry -> acc * entry.key }
}

suspend fun y2026day1part2(input: Input): Long {
    logger.info("year 2026 day 1 part 2")
    /** ID => count */
    val hashMap = mutableMapOf<Int, Int>()
    input.lineFlow().collect { line ->
        val current = line.toInt()
        hashMap.compute(current) { _, count ->
            (count ?: 0) + 1
        }
    }

    return hashMap.entries
        .sortedBy { it.value }
        .take(3)
        .also { logger.info { it } }
        .fold(1L) { acc, entry -> acc * entry.key }
}
