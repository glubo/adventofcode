package cz.glubo.adventofcode.y2026.day3

import cz.glubo.adventofcode.utils.input.TestInput
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe

/**
 * https://adventofcode.com/2026/day/3
 */
class Day3Test :
    StringSpec({

        "day3 example part 1 matches" {
            y2026day3part1(
                TestInput(
                    """
                    #...#
                    .....
                    .....
                    .....
                    #...#
                    """.trimIndent(),
                ),
            ) shouldBe 1
            y2026day3part1(
                TestInput(
                    """
                    #.###
                    .##.#
                    ##.##
                    .#.#.
                    .##.#
                    """.trimIndent(),
                ),
            ) shouldBe 1
            y2026day3part1(
                TestInput(
                    """
                    #...#
                    .....
                    ..#.#
                    .....
                    #.#.#
                    """.trimIndent(),
                ),
            ) shouldBe 2

            y2026day3part1(
                TestInput(
                    """
                    #####
                    #####
                    #####
                    #####
                    #####
                    """.trimIndent(),
                ),
            ) shouldBe 30
        }

        "day3 example part 2 matches" {
            y2026day3part2(
                TestInput(
                    """
                    #...#
                    .....
                    .....
                    .....
                    #...#
                    """.trimIndent(),
                ),
            ) shouldBe 1
            y2026day3part2(
                TestInput(
                    """
                    .#...
                    ....#
                    .....
                    #....
                    ...#.
                    """.trimIndent(),
                ),
            ) shouldBe 1
            y2026day3part2(
                TestInput(
                    """
                    ..#..
                    .....
                    #...#
                    .....
                    ..#..
                    """.trimIndent(),
                ),
            ) shouldBe 1
            y2026day3part2(
                TestInput(
                    """
                    ..#....
                    ....#..
                    .#....#
                    ...#...
                    #....#.
                    ..#....
                    ....#..
                    """.trimIndent(),
                ),
            ) shouldBe 6
            y2026day3part2(
                TestInput(
                    """
                    #.###
                    .##.#
                    ##.##
                    .#.#.
                    .##.#
                    """.trimIndent(),
                ),
            ) shouldBe 5
            y2026day3part2(
                TestInput(
                    """
                    #######
                    #######
                    #######
                    #######
                    #######
                    #######
                    #######
                    """.trimIndent(),
                ),
            ) shouldBe 196
        }
    })
