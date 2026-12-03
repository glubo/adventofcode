package cz.glubo.adventofcode.y2026.day3

import cz.glubo.adventofcode.utils.Grid
import cz.glubo.adventofcode.utils.IVec2
import cz.glubo.adventofcode.utils.input.Input
import io.klogging.noCoLogger

val logger = noCoLogger({}.javaClass.toString())

suspend fun y2026day3part1(input: Input): Long {
    logger.info("year 2026 day 3 part 1")
    val grid =
        input.grid {
            when (it) {
                '#' -> true
                '.' -> false
                else -> error("unexpected character '$it'")
            }
        }
    val width = grid.width

    /** .. position .. x2 */
    val count =
        grid
            .allIVec2()
            .filter {
                grid[it] == true
            }.sumOf { position ->
                val y = position.y
                val x = position.x
                (x + 1..<width)
                    .count { x2 ->
                        val size = x2 - x
                        when {
                            grid[IVec2(x2, y)] != true -> {
                                false
                            }

                            grid[IVec2(x, y + size)] != true -> {
                                false
                            }

                            grid[IVec2(x2, y + size)] != true -> {
                                false
                            }

                            else -> {
                                true.also {
                                    logger.info { "Found square at $position, size $size" }
                                }
                            }
                        }
                    }.toLong()
            }
    return count
}

suspend fun y2026day3part2(input: Input): Long {
    logger.info("year 2026 day 3 part 2")
    val grid =
        input.grid {
            when (it) {
                '#' -> true
                '.' -> false
                else -> error("unexpected character '$it'")
            }
        }

    /** .. position .. x2 */
    val count =
        grid
            .allIVec2()
            .filter {
                grid[it] == true
            }.sumOf { position ->
                countSquares(grid, position)
            }
    return count
}

fun countSquares(
    grid: Grid<Boolean>,
    position: IVec2,
): Long {
    val y = position.y
    val x = position.x
    val width = grid.width

    return (x + 1..<width).sumOf { x2 ->
        val dx = x2 - x
        (y - dx + 1..y + dx)
            .count { y2 ->
                val dPosition = IVec2(x2 - x, y2 - y)
                val dPosition2 = IVec2(-dPosition.y, dPosition.x)
                when {
                    grid[position + dPosition] != true -> {
                        false
                    }

                    grid[position + dPosition2] != true -> {
                        false
                    }

                    grid[position + dPosition + dPosition2] != true -> {
                        false
                    }

                    else -> {
                        true.also {
                            grid.debug { original, debugPos ->
                                when {
                                    original == false -> '.'
                                    debugPos == position -> 'X'
                                    debugPos == position + dPosition -> 'X'
                                    debugPos == position + dPosition2 -> 'X'
                                    debugPos == position + dPosition + dPosition2 -> 'X'
                                    else -> '#'
                                }
                            }
                        }
                    }
                }
            }.toLong()
    }
}
