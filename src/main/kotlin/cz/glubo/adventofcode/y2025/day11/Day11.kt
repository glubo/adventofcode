package cz.glubo.adventofcode.y2025.day11

import cz.glubo.adventofcode.utils.input.Input
import io.klogging.noCoLogger
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.toList

val logger = noCoLogger({}.javaClass.toString())

suspend fun y2025day11part1(input: Input): Long {
    logger.info("year 2025 day 11 part 1")
    val machineMap =
        input
            .lineFlow()
            .map {
                val (name, links) = it.split(": ")
                name to links.split(" ")
            }.toList()
            .toMap()

    var result = 0L
    val heads = mutableMapOf("you" to 1)
    do {
        val headName = heads.keys.first()
        val headNum = heads.remove(headName)!!
        machineMap[headName]!!.forEach { newHeadName ->
            when {
                newHeadName == "out" -> result += headNum
                heads.contains(newHeadName) -> heads[newHeadName] = heads[newHeadName]!! + headNum
                else -> heads[newHeadName] = headNum
            }
        }
    } while (heads.isNotEmpty())
    return result
}

suspend fun y2025day11part2(input: Input): Long {
    logger.info("year 2025 day 11 part 2")
    val machineMap =
        input
            .lineFlow()
            .map {
                val (name, links) = it.split(": ")
                name to links.split(" ")
            }.toList()
            .toMap()

    var result = 0L

    data class State(
        val dac: Boolean,
        val fft: Boolean,
    ) {
        fun isValid() = dac && fft

        fun nextState(name: String) =
            when (name) {
                "dac" -> State(true, fft)
                "fft" -> State(dac, true)
                else -> State(dac, fft)
            }
    }

    val heads = mutableMapOf(("svr" to State(false, false)) to 1L)

    do {
        val headState = heads.keys.first()
        val headNum = heads.remove(headState)!!

        val nextState = headState.second.nextState(headState.first)

        machineMap[headState.first]!!.forEach { newHeadName ->
            val key = newHeadName to nextState
            when {
                newHeadName == "out" -> {
                    logger.debug { "out $headState $headNum" }
                    result += if (nextState.isValid()) headNum else 0
                }

                heads.contains(key) -> {
                    heads[key] = heads[key]!! + headNum
                }

                else -> {
                    heads[key] = headNum
                }
            }
        }
    } while (heads.isNotEmpty())
    return result
}
