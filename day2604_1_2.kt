import java.io.File
import kotlin.math.*

fun perilousPier(in1: Int): Int {
    var puzzleInput = listOf("rgbrgbrgbr","?rv","o??v???y","??bg?v??","??b?????","???")
    if (in1 == 2) puzzleInput = listOf("rro???g?g?????r???????g???yy?v?o???vb?g???y??v?or????r?o????????r??v?r")
    
    var result = 0
    
    puzzleInput.forEach {
        for (i in 1..it.length-1) {
            val shortestCommon = it.chunked(i).map {it.padEnd(i,'?')}
            var ident = true
            for (j in 0..i-1) {
                var checkIdent = mutableListOf<Char>()
                shortestCommon.forEach{
                    checkIdent.add(it[j])
                }
                checkIdent = checkIdent.distinct().toMutableList()
                if (checkIdent.size > 2) {
                    ident = false
                    break
                }
                if (checkIdent.size == 2 && !checkIdent.contains('?')) {
                    ident = false
                    break
                }
            }
            if (ident) {
                result += i
                break
            } 
            if (i == it.length-1 && ident == false) {
                result += i+1
            }            
        }
    }
    return result
}

fun main() {
    var t1 = System.currentTimeMillis()

    val solution1 = perilousPier(1)
    val solution2 = perilousPier(2)

// print solution for part 1
    println("*******************************")
    println("--- Day 1: Perilous Pier ---")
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
