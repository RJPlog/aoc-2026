import java.io.File
import kotlin.math.*

var puzzleInput11 = listOf("acc = acc + 48 if acc < 460", "acc = 1538 - acc","acc = 2109 - acc if acc > 1055","acc = acc + 513","acc = acc + -8 if acc > 1554","acc = 3937 - acc","acc = 4773 - acc if acc > 2385","acc = acc + 1 if acc > 2380","acc = 4765 - acc if acc < 2382","acc = acc + -1 if acc < 2384","acc = 4769 - acc if acc < 2385","acc = acc + -359")

fun sprawlingWarehousePart2(): Long {
    var posLocs = mutableListOf<Long>()
    posLocs.add(2026L)
    var posLocsPrev = mutableListOf<Long>()
	
	println(puzzleInput11.size)
    
    for(i in puzzleInput11.size-1 downTo 0) {
        var inst = puzzleInput11[i]
        //println(inst)
        posLocs.forEach {
 	       if (inst.contains("if acc <")) {
               if (inst.contains("acc +")) {
					var accOld = it - inst.split(" ")[4].toLong()
                    if (accOld < inst.split(" ")[8].toLong()) posLocsPrev.add(accOld)
                    if (it >= inst.split(" ")[8].toLong()) posLocsPrev.add(it)
               }
               if (inst.contains("- acc")) {
                    var accOld = inst.split(" ")[2].toLong() - it
					if (accOld <= inst.split(" ")[8].toLong()) posLocsPrev.add(accOld)
                    if (it >= inst.split(" ")[8].toLong()) posLocsPrev.add(it)
               }
  
      	  	} else if (inst.contains("if acc >")) {
               if (inst.contains("acc +")) {
					var accOld = it - inst.split(" ")[4].toLong()
                    if (accOld >= inst.split(" ")[8].toLong()) posLocsPrev.add(accOld)
                    if (it <= inst.split(" ")[8].toLong()) posLocsPrev.add(it)
               }
               if (inst.contains("- acc")) {
                    var accOld = inst.split(" ")[2].toLong() - it
					if (accOld >= inst.split(" ")[8].toLong()) posLocsPrev.add(accOld)
                    if (it <= inst.split(" ")[8].toLong()) posLocsPrev.add(it)
               }
  
      	  	} else if (inst.contains("- acc")) {
            	posLocsPrev.add(inst.split(" ")[2].toLong() - it)
        	} else if (inst.contains("acc +")) {
           		posLocsPrev.add(it - inst.split(" ")[4].toLong())
        	}
        }
        println("$i ${posLocs.size}")
        //println(posLocsPrev)
        //println()
        posLocs.clear()
        posLocs.addAll(posLocsPrev.distinct())
        posLocsPrev.clear()
    }
    
    return posLocs.size.toLong()
}


fun sprawlingWarehouse(): Long {
	var acc = 2026L
    puzzleInput11.forEach{
        if (it.contains("if acc <")) {
            if (acc < it.split(" ")[8].toLong()) {
                if (it.contains("acc +")) {
                    acc += it.split(" ")[4].toLong()
                } else if (it.contains("- acc")) {
                    acc = it.split(" ")[2].toLong() - acc
                }
            }
        } else if (it.contains("if acc >")) {
            if (acc > it.split(" ")[8].toLong()) {
                if (it.contains("acc +")) {
                    acc += it.split(" ")[4].toLong()
                } else if (it.contains("- acc")) {
                    acc = it.split(" ")[2].toLong() - acc
                }
            }
        } else if (it.contains("- acc")) {
            acc = it.split(" ")[2].toLong() - acc
        } else if (it.contains("acc +")) {
           acc += it.split(" ")[4].toLong()
        }
    }
    return acc
}

fun main() {
    var t1 = System.currentTimeMillis()

    val solution1 = sprawlingWarehouse()
    val solution2 = sprawlingWarehousePart2()

// print solution for part 1
    println("*******************************")
    println("--- Day 11: Sprawling Warehouse ---")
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
