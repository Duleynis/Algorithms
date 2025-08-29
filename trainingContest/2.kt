package Algorithms.trainingContest

import kotlin.math.ceil
import kotlin.math.log2

fun main() {
    val partCount = readln().toDouble()
    println((ceil( log2(partCount))).toInt())
}
//Решение #2 (более простое для понимания)
//    fun cut(partCount : Int){
//        if(partCount < 2)
//            return
//
//        if(partCount % 2 == 0){
//            cut(partCount / 2)
//        }
//        else{
//            cut((partCount + 1) / 2)
//        }
//
//        cutCount += 1
//    }
//
//    cut(partCount)
//    println(cutCount)