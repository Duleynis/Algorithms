package Algorithms.trainingContest

import kotlin.math.pow

fun main(){
    val firstLine = readln().split(" ").map { it.toInt() }
    val operationCount = firstLine[1]
    val numbers = readln().split(" ")

    val profits : MutableList<Long> = mutableListOf()
    for(number in numbers){
        for(i in number.indices){
            val digit = number[i].digitToInt()
            if(digit == 9)
                continue

            val power = number.length - i - 1
            val profit = ((9 - digit) * 10.0.pow(power)).toLong()
            profits.add(profit)
        }
    }

    profits.sortByDescending { it }
    println(profits.take(operationCount).sum())
}