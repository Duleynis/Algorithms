package Algorithms.trainingContest

fun main(){
    val data = readln().split(" ").map { it.toLong() }
    val left = data[0]
    val right = data[1]

    var testCount = 0

    var krat = 0L
    repeat(right.toString().length){
        krat = krat * 10 + 1

        for(digit in 1..9){
            val palindrom = krat * digit
            if(palindrom >= left && palindrom <= right){
                testCount += 1
            }
        }
    }
    println(testCount)
}