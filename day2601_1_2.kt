import java.io.File
import kotlin.math.*

fun dustyShed(in1: Int): Int {
        
    //File("day2601_puzzle_input.txt").forEachLine {...}
    
    val puzzleInput = listOf("57","57","55","57","76","78","57","45","43","78","43","76","43","78","57","45","57","76","43","43","76")
    
    // Alternative 1
    val ids = puzzleInput.distinct()
    val idsCounted = mutableListOf<Pair<Int, Int>>()
    
    for(i in 0..ids.size-1) {
        idsCounted.add(Pair(ids[i].toInt(), puzzleInput.count {it == ids[i]}))
    }

 	// Alternative 2
    val idsCounted_2 = puzzleInput
        .groupingBy { it.toInt() }
        .eachCount()       					 // output: map 
        .map { (id, count) -> id to count }  // convert map to pairs
       .toMutableList()
    
    idsCounted.sortByDescending {it.second}
	
    if (in1 == 2) {
        idsCounted.sortBy {it.second}
    	return idsCounted[0].first * idsCounted[1].first * idsCounted[2].first
    }
    
    return idsCounted[0].first * idsCounted[1].first * idsCounted[2].first
}


fun main() {
    var t1 = System.currentTimeMillis()

    val solution1 = dustyShed(1)
    val solution2 = dustyShed(2)

// print solution for part 1
    println("*******************************")
    println("--- Day 1: Dusty Shed ---")
    println("*******************************")
    println("Solution for part1")
    println("   You get $solution1 if you multiply together the three IDs which appear most often")
    println()

// print solution for part 2
    println("*******************************")
    println("Solution for part2")
    println("   You get $solution2 if you multiply together the three IDs which appear last often")
    println()

    t1 = System.currentTimeMillis() - t1
    println("puzzle solved in ${t1} ms")
}
