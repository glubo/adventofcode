package cz.glubo.adventofcode.y2025.day11

import cz.glubo.adventofcode.utils.input.TestInput
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe

/**
 * https://adventofcode.com/2025/day/11
 */
class Day11Test :
    StringSpec({

        "day11 example part 1 matches" {
            y2025day11part1(
                TestInput(
                    """
                    aaa: you hhh
                    you: bbb ccc
                    bbb: ddd eee
                    ccc: ddd eee fff
                    ddd: ggg
                    eee: out
                    fff: out
                    ggg: out
                    hhh: ccc fff iii
                    iii: out
                    """.trimIndent(),
                ),
            ) shouldBe 5
        }

        "day11 example part 2 matches" {
            y2025day11part2(
                TestInput(
                    """
                    svr: aaa bbb
                    aaa: fft
                    fft: ccc
                    bbb: tty
                    tty: ccc
                    ccc: ddd eee
                    ddd: hub
                    hub: fff
                    eee: dac
                    dac: fff
                    fff: ggg hhh
                    ggg: out
                    hhh: out
                    """.trimIndent(),
                ),
            ) shouldBe 2
        }
    })
