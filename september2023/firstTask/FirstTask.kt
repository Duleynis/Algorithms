package Algorithms.september2023.firstTask

import java.io.BufferedReader
import java.io.File

fun main() {
    val balance : Int
    val revolversPrices : MutableList<Int> = mutableListOf()
    File("src/Algorithms/september2023/firstTask/test.txt").bufferedReader().use { reader : BufferedReader ->
        val firstLine = reader.readLine().split(" ")
        balance = firstLine[1].toInt()

        reader.useLines { linesSeq : Sequence<String> ->
            linesSeq.forEach { line : String ->
                line.split(" ").forEach { revolverPrice : String ->
                    revolversPrices.add(revolverPrice.toInt())
                }
            }
        }
    }

    var result = 0
    revolversPrices.forEach { revolverPrice : Int ->
        if (revolverPrice <= balance){
            result = maxOf(result,revolverPrice)
        }
    }
    println(result)
}