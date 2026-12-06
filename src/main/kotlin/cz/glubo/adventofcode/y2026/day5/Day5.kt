package cz.glubo.adventofcode.y2026.day5

import cz.glubo.adventofcode.utils.input.Input
import cz.glubo.adventofcode.y2026.day5.OperationType.APPEND
import cz.glubo.adventofcode.y2026.day5.OperationType.BACKSPACE
import cz.glubo.adventofcode.y2026.day5.OperationType.DIV
import cz.glubo.adventofcode.y2026.day5.OperationType.MULT
import cz.glubo.adventofcode.y2026.day5.OperationType.OCT
import cz.glubo.adventofcode.y2026.day5.OperationType.REPLACE
import io.klogging.noCoLogger
import kotlinx.coroutines.flow.first

val logger = noCoLogger({}.javaClass.toString())

suspend fun y2026day5part1(input: Input): Long {
    logger.info("year 2026 day 5 part 1")
    val buttons = parseButtons(input)

    val found = mutableSetOf<Int>()

    fun explore(
        current: Int,
        lvl: Int,
    ) {
        buttons.forEach { button ->
            val result = apply(current, button)
            found.add(result)
            if (lvl > 0) {
                explore(result, lvl - 1)
            }
        }
    }
    explore(0, 2)

    return found.sum().toLong()
}

suspend fun y2026day5part2(input: Input): Long {
    logger.info("year 2026 day 5 part 2")
    val buttons = parseButtons(input)

    val found = mutableSetOf<Int>()
    val toExplore = mutableListOf<Int>(0)

    fun explore(current: Int) {
        buttons.forEach { button ->
            val result = apply(current, button)
            when {
                found.contains(result) -> {}

                result > 9999 -> {}

                else -> {
                    found.add(result)
                    toExplore.add(result)
                }
            }
        }
    }

    while (toExplore.isNotEmpty()) {
        explore(toExplore.removeLast())
    }

    return found.sum().toLong()
}

enum class OperationType {
    APPEND,
    MULT,
    DIV,
    REPLACE,
    OCT,
    BACKSPACE,
}

data class Op(
    val type: OperationType,
    val param: Int? = null,
    val param2: Int? = null,
)

fun apply(
    current: Int,
    op: Op,
): Int =
    when (op.type) {
        APPEND -> {
            current * 10 + op.param!!
        }

        MULT -> {
            current * op.param!!
        }

        DIV -> {
            current / op.param!!
        }

        REPLACE -> {
            current
                .toString()
                .replace(
                    op.param!!.toString(),
                    op.param2!!.toString(),
                ).toInt()
        }

        OCT -> {
            current.toString(8).toInt()
        }

        BACKSPACE -> {
            val str =
                current
                    .toString()
            if (str.length > 1) {
                str
                    .dropLast(1)
                    .toInt()
            } else {
                0
            }
        }
    }

private suspend fun parseButtons(input: Input): List<Op> =
    input
        .lineFlow()
        .first()
        .split("] [")
        .map { it.removePrefix("[").removeSuffix("]") }
        .map {
            when {
                it.startsWith("*") -> {
                    Op(MULT, it.removePrefix("*").toInt())
                }

                it.startsWith("/") -> {
                    Op(DIV, it.removePrefix("/").toInt())
                }

                it.startsWith("*") -> {
                    Op(MULT, it.removePrefix("*").toInt())
                }

                it.contains("->") -> {
                    val (p1, p2) = it.split("->").map { it.toInt() }
                    Op(REPLACE, p1, p2)
                }

                it == "oct" -> {
                    Op(OCT)
                }

                it == "bksp" -> {
                    Op(BACKSPACE)
                }

                else -> {
                    Op(APPEND, it.toInt())
                }
            }
        }
