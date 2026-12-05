import java.io.File
import kotlin.math.*

fun selectNextTime(in1: String, in2: Int): Int {
    var number = in2
    when (in1) {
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
    return number
}

fun rhythmicFactory(in1: Int): Int {
    
    val activeNumbers = mutableListOf<Int>()
    val passiveNumbers = mutableListOf<Int>()
    activeNumbers.add(0)
    
    val puzzleInput = "[9] [*9] [/2] [1->9] [oct] [bksp]"

    val instructions = puzzleInput.split(" ")
    
    var n=0
    var partSelector = false
    if (in1 == 2) partSelector = true
    while(!activeNumbers.isEmpty() && (n < 3 || partSelector)) {
        val activeNumbersNew = mutableListOf<Int>()
        n += 1
        activeNumbers.forEach{
            val currentNumber = it
            instructions.forEach {
                val dut = selectNextTime(it, currentNumber)
                if (!activeNumbers.contains(dut) && !passiveNumbers.contains(dut)) activeNumbersNew.add(dut)
            }
        }
        passiveNumbers.addAll(activeNumbers.distinct())
        activeNumbers.clear()
        activeNumbers.addAll(activeNumbersNew.distinct())
    }
    return passiveNumbers.sum() + activeNumbers.sum()
}

fun main() {
    var t1 = System.currentTimeMillis()

    val solution1 = rhythmicFactory(1)
    val solution2 = rhythmicFactory(2)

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
