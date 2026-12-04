package cz.glubo.adventofcode.y2026.day4

import cz.glubo.adventofcode.utils.input.TestInput
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe

/**
 * https://adventofcode.com/2026/day/4
 */
class Day4Test :
    StringSpec({

        "day4 example part 1 matches" {
            y2026day4part1(
                TestInput(
                    """
                    rgbrgbrgbr
                    """.trimIndent(),
                ),
            ) shouldBe 3
            y2026day4part1(
                TestInput(
                    """
                    ?rv
                    """.trimIndent(),
                ),
            ) shouldBe 2
            y2026day4part1(
                TestInput(
                    """
                    o??v???y
                    """.trimIndent(),
                ),
            ) shouldBe 5
            y2026day4part1(
                TestInput(
                    """
                    ????b?????
                    """.trimIndent(),
                ),
            ) shouldBe 1
        }

        "day4 example part 2 matches" {
            y2026day4part2(
                TestInput(
                    """
                    rro??
                    ?g
                    ?g???
                    ??r?????
                    ??g?
                    ??
                    yy?v?o
                    ???v
                    b?g??
                    ?y??v?or
                    ????r?o
                    ??
                    ?????
                    ?r??v?r
                    """.trimIndent(),
                ),
            ) shouldBe 16
        }
    })
