package Algorithms.september2023.fourthTask

import java.io.File

fun main(){
    //Input data
    var stealDollars : Long
    val nominals : List<Long>

    //Output data
    val stolenNominals : MutableList<Long> = mutableListOf()

    File("src/Algorithms/september2023/fourthTask/test4.txt").bufferedReader().use { reader ->
        val firstLine = reader.readLine().split(" ").map { it.toLong() }
        stealDollars = firstLine[0]

        nominals = reader.readLine()
            .split(" ")
            .map { it.toLong() }
            .flatMap { listOf(it , it) }
            .filter { it <= stealDollars }
    }

    var successOperation = false
    fun collectOperation(currentSum : Long, banknoteStolenCount:  Int, banknoteIndex : Int) : Boolean {
        if(successOperation)
            return true

        if(currentSum == stealDollars){
            File("src/Algorithms/september2023/fourthTask/output.txt").bufferedWriter().use{ writer ->
                writer.write("$banknoteStolenCount\n")
                writer.write(stolenNominals.joinToString (" "))
            }
            successOperation = true
            return true
        }

        if(currentSum > stealDollars || banknoteIndex == nominals.size)
            return false

        //Take banknote
        stolenNominals.add(nominals[banknoteIndex])
        collectOperation(currentSum + nominals[banknoteIndex],
            banknoteStolenCount + 1, banknoteIndex + 1)

        stolenNominals.remove(stolenNominals[stolenNominals.lastIndex])

        //Skip banknote
        collectOperation(currentSum, banknoteStolenCount, banknoteIndex + 1)
        return successOperation
    }

    if(!collectOperation(0,0,0)){
        File("src/Algorithms/september2023/fourthTask/output.txt").bufferedWriter().use { writer ->
            writer.write("-1")
        }
        return
    }
}