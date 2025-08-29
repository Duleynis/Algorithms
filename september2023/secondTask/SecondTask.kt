package Algorithms.september2023.secondTask

import java.io.BufferedReader
import java.io.File

fun main() {
    val result = 0
    val word = "sheri"
    val dict = mutableMapOf<Char, Int>()

    val s = File("src/Algorithms/september2023/secondTask/test1.txt").bufferedReader().use { reader : BufferedReader ->
        reader.readText()
    }

    val fCount = s.count{it == 'f'}
    if(fCount >= 2 && word.all { it in s }){
        dict['f'] = fCount / 2
        s.forEach { symbol : Char ->
            if(word.contains(symbol)){
                dict[symbol] = dict.getOrPut(symbol) { 0 } + 1
            }
        }
        println(dict.values.minOrNull())
    }
    else
        println(result)
}