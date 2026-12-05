import java.io.File
import kotlin.math.*

fun farmLand(in1: String): Int {
    val pattern = "roygbv"
    val puzzleInput = in1
    var result = 0
    
    puzzleInput.windowed(2).forEach{
        val start = it[0]
        val end = it[1]
   
        if (pattern.indexOf(start) < pattern.indexOf(end)) {
            result += pattern.indexOf(end) - pattern.indexOf(start)
        } else if (pattern.indexOf(start) > pattern.indexOf(end)) {
            result += 6 - (pattern.indexOf(start) - pattern.indexOf(end))
        } else {
            result += 6
        }
    }    
    return result
}

fun farmLand2(in1: String): Int {
    var result = 0
    var puzzleInput = in1
    val programCount = puzzleInput.groupingBy {it}.eachCount().map { (id, count) -> id to count }.toMutableList()
    var programColors = mutableListOf<Char>()
    
    // sum up distances for identical colors
    programCount.forEach {
        result += (it.second -1)*6
        programColors.add(it.first)
    }

    var currentPos = 'r'
    while(true) {
        programColors.remove(currentPos)
        if (programColors.isEmpty()) break

        //calulate dist from current pos to all otheres
        var distList = mutableListOf<Pair<Char,Int>>()
        programColors.forEach {
            distList.add(Pair(it, farmLand(currentPos + it.toString())))
        }
        distList.sortByDescending {it.second}
		
        // add steps of next max dist color
        result += distList[0].second
        currentPos = distList[0].first
    }
    
    return result
}

fun main() {
    var t1 = System.currentTimeMillis()
    
    val puzzleInput = "obbvb"

    val solution1 = farmLand("r" + puzzleInput)
    val solution2 = farmLand2("r" + puzzleInput)

// print solution for part 1
    println("*******************************")
    println("--- Day 2: Fulminating Farmland ---")
    println("*******************************")
    println("Solution for part1")
    println("   The program would cause the robot to travel a distance of $solution1 if you multiply together the three IDs which appear most often")
    println()

// print solution for part 2
    println("*******************************")
    println("Solution for part2")
    println("   The distance after rearranging would be $solution2")
    println()

    t1 = System.currentTimeMillis() - t1
    println("puzzle solved in ${t1} ms")
}
