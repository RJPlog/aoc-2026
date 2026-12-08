import java.io.File
import kotlin.math.*

fun wordPass(in1: Int): String {
	val seed = "abcde"
    var pwStart = 60
    val pwLength = 8
    var pw = seed
    var n = 1
    while (pw.length < pwStart + pwLength) {
        var addOn = pw.substring(0, n)
        pw = pw.drop(1)
        pwStart -= 1
        pw += addOn.reversed()
        n += 1
    }
    println(pw.length)
    return pw.substring(pwStart-1, pwStart - 1 + pwLength)
}

fun main() {
    var t1 = System.currentTimeMillis()

    val solution1 = wordPass(1)
   // val solution2 = lavaFlow(2)

// print solution for part 1
    println("*******************************")
    println("--- Day 8: Word Pass ---")
    println("*******************************")
    println("Solution for part1")
    println("   $solution1")   //  dceacbed
    println()

// print solution for part 2
    println("*******************************")
    println("Solution for part2")
  //  println("   $solution2")
    println()

    t1 = System.currentTimeMillis() - t1
    println("puzzle solved in ${t1} ms")
}
