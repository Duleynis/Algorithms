package Algorithms.trainingContest

fun main(){
    readln()
    val students = mutableListOf(-9999)
    students.addAll(readln().split(" ").map { it.toInt() })

    var errorCount = 0
    var first = -1
    var second = -1
    for(i in 1 until students.size){
        if(students[i] % 2 != i % 2){
            errorCount += 1

            if(errorCount > 2){
                break
            }

            if(first == -1)
                first = i
            else
                second = i
        }
    }

    if(errorCount == 2){
        if(students[first] % 2 != students[second] % 2){
            println("$first $second")
            return
        }
    }

    else if(errorCount == 0) {
        if(students.size - 1 > 2){
            println("1 3")
            return
        }
    }
    println("-1 -1")
}