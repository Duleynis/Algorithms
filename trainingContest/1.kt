package Algorithms.trainingContest

fun main(){
    val mobileData = readln().split(" ").map { it.toInt() }
    val cost = mobileData[0]
    val size = mobileData[1]
    val MB_Cost = mobileData[2]
    val usageNextMonth = mobileData[3]

    if((usageNextMonth - size) > 0){
        println(cost + (usageNextMonth - size) * MB_Cost)
        return
    }
    println(cost)
}