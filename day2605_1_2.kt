import java.io.File
import kotlin.math.*

fun selectTime(in1: List<String>): Int {
    var number = 0
    in1.forEach {
                    when (it) {
                        "[9]" -> if (number <=999) number = (number.toString() + "9").toInt()
                        "[*9]" -> if (number*9 < 10000) number = number * 9
                        "[/2]" -> number = number / 2
                        "[1->9]" -> number = number.toString().replace("1","9").toInt()
                        "[oct]" -> if (number.toString(8).length < 5) number = number.toString(8).toInt()
                        "[bksp]" -> {
                            if (number > 10) number = number.toString().dropLast(1).toInt()
                            else number = 0
                        }
                    }
                }
    return number
}

fun rhythmicFactory(): Int {
    var puzzleInput = "[9] [*9] [/2] [1->9] [oct] [bksp]"
    val instructions = puzzleInput.split(" ")
    var result = 0
    val numbersPossible = mutableListOf<Int>()
    
    instructions.forEach {
        val firstButton = it
        numbersPossible.add(selectTime(listOf(it)))
        instructions.forEach {
            val secondButton = it
            numbersPossible.add(selectTime(listOf(firstButton, secondButton)))
            instructions.forEach {
                val thirdButton = it
                numbersPossible.add(selectTime(listOf(firstButton, secondButton, thirdButton)))
            }
        }
    }

    return numbersPossible.distinct().sum()
}

fun rhythmicFactory2(in1: Int): Int {

    return 1
}

fun main() {
    var t1 = System.currentTimeMillis()

    val solution1 = rhythmicFactory()
    val solution2 = rhythmicFactory2(2)

// print solution for part 1
    println("*******************************")
    println("--- Day 5: Rhytmic Facory ---")
    println("*******************************")
    println("Solution for part1")
    println("   $solution1")
    println()

// print solution for part 2
    println("*******************************")
    println("Solution for part2")
    println("   $solution2")
    println()

    t1 = System.currentTimeMillis() - t1
    println("puzzle solved in ${t1} ms")
}
