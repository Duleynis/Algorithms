package Algorithms.september2023.fourthTask
import java.io.File
import kotlin.collections.iterator

fun main(){
    //Input data
    var stealDollars : Long
    val nominals : MutableMap<Long, Int>

    File("src/Algorithms/september2023/fourthTask/test4.txt").bufferedReader().use { reader ->
        val firstLine = reader.readLine().split(" ").map { it.toLong() }
        stealDollars = firstLine[0]

        nominals = reader.readLine()
            .split(" ")
            .map { it.toLong() }
            .filter { it <= stealDollars }
            .associateWith { 2 }
            .toMutableMap()
    }

    //Any element in nominals > stealDollars
    if(nominals.isEmpty()){
        File("src/Algorithms/september2023/fourthTask/output.txt").bufferedWriter().use { writer ->
            writer.appendLine("-1")
        }
        return
    }

    fun sumBankNotes() : Long {
        var sum : Long = 0
        nominals.forEach { nominal, bankNoteCount ->
            sum += nominal * bankNoteCount
        }
        return sum
    }

    //Any element in nominals <= stealDollars and sum(elements) is unknown
    val bankNotesSum  = sumBankNotes()
    when{
        bankNotesSum < stealDollars -> {
            File("src/Algorithms/september2023/fourthTask/output.txt").bufferedWriter().use { writer ->
                writer.write("-1")
                }
            return
        }
        bankNotesSum == stealDollars -> {
            File("src/Algorithms/september2023/fourthTask/output.txt").bufferedWriter().use { writer ->
                writer.appendLine(nominals.values.sum().toString())
                for(nominal in nominals.keys){
                    writer.write("$nominal ")
                    writer.write("$nominal ")
                }
            }
            return
        }
    }

    //Greedy
    while(nominals.isNotEmpty()){
        val stolenNominals : MutableList<Long> = mutableListOf()
        val copyNominals = nominals.toMutableMap()
        val banknoteStolenCount = collectOperation(stealDollars, copyNominals, stolenNominals)

        if(stolenNominals.sum() == stealDollars){
            File("src/Algorithms/september2023/fourthTask/output.txt").bufferedWriter().use { writer ->
                writer.appendLine(banknoteStolenCount.toString())
                writer.appendLine(stolenNominals.joinToString(" "))
            }
            return
        }
        else
            nominals.remove(nominals.keys.max())
    }

    File("src/Algorithms/september2023/fourthTask/output.txt").bufferedWriter().use { writer ->
        writer.appendLine("-1")
    }
}

fun collectOperation(stealDollars : Long, nominals : MutableMap<Long, Int>, stolenNominals : MutableList<Long>) : Int{
    var currentStealDollars = stealDollars
    var banknoteStolenCount = 0
    val nominalsKeys = nominals.keys

    fun isStealDollarsAlreadyExists() : Int{
        for((nominal, bankNoteCount) in nominals){
            if(currentStealDollars == nominal || currentStealDollars == nominal * bankNoteCount){
                when(currentStealDollars) {
                    nominal -> {
                        banknoteStolenCount += 1
                        stolenNominals.add(nominal)
                    }
                    nominal * bankNoteCount ->{
                        banknoteStolenCount += 2
                        stolenNominals.add(nominal)
                        stolenNominals.add(nominal)
                    }
                    else -> 0
                }
                return banknoteStolenCount
            }
        }
        return -1
    }

    val existResult = isStealDollarsAlreadyExists()
    if(existResult != -1)
        return existResult

    var maxNominal = nominals.keys.max()
    while(nominalsKeys.any { it <= currentStealDollars - maxNominal } ){
        currentStealDollars = currentStealDollars - maxNominal
        banknoteStolenCount += 1
        stolenNominals.add(maxNominal)

        nominals[maxNominal]?.let { nominals[maxNominal] = it - 1 }
        if(nominals[maxNominal] == 0)
            nominals.remove(maxNominal)

        val existResult = isStealDollarsAlreadyExists()
        if(existResult != -1)
            return existResult

        nominals.keys.filter { it > currentStealDollars }.forEach { nominals.remove(it) }
        if(nominals.isNotEmpty())
            maxNominal = nominalsKeys.max()
        else
            break
    }

    return banknoteStolenCount
}