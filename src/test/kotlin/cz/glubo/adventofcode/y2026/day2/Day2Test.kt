package cz.glubo.adventofcode.y2026.day2

import cz.glubo.adventofcode.utils.input.TestInput
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe

/**
 * https://adventofcode.com/2026/day/2
 */
class Day2Test :
    StringSpec({

        "day2 example part 1 matches" {
            y2026day2part1(
                TestInput(
                    """
                    obbvb
                    """.trimIndent(),
                ),
            ) shouldBe 16
            y2026day2part1(
                TestInput(
                    """
                    roygbv
                    """.trimIndent(),
                ),
            ) shouldBe 11
            y2026day2part1(
                TestInput(
                    """
                    vbgyor
                    """.trimIndent(),
                ),
            ) shouldBe 30
            y2026day2part1(
                TestInput(
                    """
                    vvvvvv
                    """.trimIndent(),
                ),
            ) shouldBe 35
        }

        "day2 example part 2 matches" {
            y2026day2part2(
                TestInput(
                    """
                    rybryb
                    """.trimIndent(),
                ),
            ) shouldBe 32
            y2026day2part2(
                TestInput(
                    """
                    vrvbvg
                    """.trimIndent(),
                ),
            ) shouldBe 33
            y2026day2part2(
                TestInput(
                    """
                    groovyyoyo
                    """.trimIndent(),
                ),
            ) shouldBe 55
            y2026day2part2(
                TestInput(
                    """
                    roygbvroygbvroygbv
                    """.trimIndent(),
                ),
            ) shouldBe 103
        }
    })
