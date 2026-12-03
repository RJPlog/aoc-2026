import java.io.File
import kotlin.math.*

fun foggyForest(): Int {
    var puzzleInput = listOf("#####","#####","#####","#####","#####")
    val width = puzzleInput[0].length
    val height = puzzleInput.size
    var result = 0
    
    for (i in 0..height-1-1) {
        for (j in 0..width-2) {
            for (k in j+1..width-1) {
                if (i + k-j < height) {
                    if (puzzleInput[i][j] == '#' && puzzleInput[i][k] == '#' && puzzleInput[i+ k-j][j] == '#' && puzzleInput[i + k-j][k] == '#') {
                    	result += 1
                	}
                }
            }
        }
    }
    
    return result
}

fun foggyForest2(): Int {
    var puzzleInput = listOf("#######","#######","#######","#######","#######","#######","#######")

    val width = puzzleInput[0].length
    val height = puzzleInput.size
    var result = 0
    
    for (y in 0..height-2) {
        for (x in 0..width-2) {

            if (puzzleInput[y][x] == '#') { // nächster Eckpunkt links/oben
            
            // suche von dort aus im Urzeigersinn Quadrate
            for (y2 in y..height-1) {
                for (x2 in x+1..width-1) {
                    
                    if (puzzleInput[y2][x2] == '#') {  // Ecke rechts

                        var disty = y2-y
                        var distx = x2-x

                        if (y2 + distx < height && x2 - disty >= 0) {
                            var y3 = y2 + distx
                            var x3 = x2 - disty
 
                            if (puzzleInput[y3][x3] == '#') { // Ecke unten
                                if (x3 - distx >= 0) {

                                    var y4 = y3 - disty
                                    var x4 = x3 - distx
                                    if (puzzleInput[y4][x4] == '#'){ // Ecke links
                                        result += 1
                                    }
                                }
                            }
                        }
                    }
                } 
            }
        	}        
    	}
    }                  
    return result
}

fun main() {
    var t1 = System.currentTimeMillis()

    val solution1 = foggyForest()
    val solution2 = foggyForest2()

// print solution for part 1
    println("*******************************")
    println("--- Day 1: Foggy Forest ---")
    println("*******************************")
    println("Solution for part1")
    println("   The map contains $solution1 squares")
    println()

// print solution for part 2
    println("*******************************")
    println("Solution for part2")
    println("   Allowing the map for rotation contains $solution2 squares")
    println()

    t1 = System.currentTimeMillis() - t1
    println("puzzle solved in ${t1} ms")
}
