package Algorithms.trainingContest

fun main(){
    val firstLine = readln().split(" ").map { it.toInt() }
    val time = firstLine[1]

    val floors = readln().split(" ").map { it.toInt() - 1 }

    val employeeNumber = readln().toInt() - 1

    var elevationTime = 0
    for(floor in 0 until employeeNumber){
        elevationTime += floors[floor + 1] - floors[floor]
    }

    if(elevationTime <= time){
        for(floor in employeeNumber until floors.lastIndex){
            elevationTime += floors[floor + 1] - floors[floor]
        }
        println(elevationTime)
        return
    }

    var descentTime = 0
    for(floor in floors.lastIndex downTo employeeNumber + 1){
        descentTime += floors[floor] - floors[floor - 1]
    }

    if(descentTime <= time){
        for(floor in employeeNumber downTo 1){
            descentTime += floors[floor] - floors[floor - 1]
        }
        println(descentTime)
        return
    }

    if(descentTime < elevationTime)
        println(descentTime * 2 + elevationTime)
    else
        println(elevationTime * 2 + descentTime)
}