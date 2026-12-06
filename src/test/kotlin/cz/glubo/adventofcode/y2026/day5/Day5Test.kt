package cz.glubo.adventofcode.y2026.day5

import cz.glubo.adventofcode.utils.input.TestInput
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe

/**
 * https://adventofcode.com/2026/day/5
 */
class Day5Test :
    StringSpec({

        "day5 example part 1 matches" {
            y2026day5part1(
                TestInput(
                    """
                    [9] [*9] [/2] [1->9] [oct] [bksp]
                    """.trimIndent(),
                ),
            ) shouldBe 4268
        }

        "day5 example part 2 matches" {
            y2026day5part2(
                TestInput(
                    """
                    [9] [*9] [/2] [1->9] [oct] [bksp]
                    """.trimIndent(),
                ),
            ) shouldBe 35332647
        }
    })
