package cz.glubo.adventofcode.y2026.day1

import cz.glubo.adventofcode.utils.input.TestInput
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe

/**
 * https://adventofcode.com/2026/day/1
 */
class Day1Test :
    StringSpec({

        "day1 example part 1 matches" {
            y2026day1part1(
                TestInput(
                    """
                    57
                    57
                    55
                    57
                    76
                    78
                    57
                    45
                    43
                    78
                    43
                    76
                    43
                    78
                    57
                    45
                    57
                    76
                    43
                    43
                    76
                    """.trimIndent(),
                ),
            ) shouldBe 186276L
        }

        "day1 example part 2 matches" {
            y2026day1part2(
                TestInput(
                    """
                    57
                    57
                    55
                    57
                    76
                    78
                    57
                    45
                    43
                    78
                    43
                    76
                    43
                    78
                    57
                    45
                    57
                    76
                    43
                    43
                    76
                    """.trimIndent(),
                ),
            ) shouldBe 193050L
        }
    })
