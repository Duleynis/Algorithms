package Algorithms.september2023.sixthTask

import java.io.File

fun main(){
    val bands : MutableList<MutableList<Int>> = mutableListOf()
    val questions : MutableList<List<Int>> = mutableListOf()

    val spiritEntryCount: MutableMap<Int,Int> = mutableMapOf()
    File("src/Algorithms/september2023/sixthTask/test2.txt").bufferedReader().use { reader ->
        val firstLine = reader.readLine().split(" ").map { it.toInt() }

        val spiritCount = firstLine[0]

        spiritEntryCount.putAll((1..spiritCount).associateWith { 1 })

        (1..spiritCount).forEach {
            bands.add(mutableListOf(it))
        }

        while(true){
            reader.readLine()?.let { line ->
                questions.add(line.split(" ").map { it.toInt() })
            } ?: break
        }
    }

    var bandXIndex = -999
    var bandYIndex = -9999

    fun getBandsIndexes(x : Int, y : Int) {
        bandXIndex = -999
        bandYIndex = -9999
        for(bandIndex in 0 until bands.size){
            for(spirit in bands[bandIndex]){
                if(x == spirit)
                    bandXIndex = bandIndex

                if(y == spirit)
                    bandYIndex = bandIndex

                if(bandXIndex != -999 && bandYIndex != -9999)
                    return
            }
        }
    }

    fun bandsUnion(x : Int, y : Int){
        getBandsIndexes(x,y)

        if(bandXIndex == bandYIndex)
            return

        bands[bandXIndex].addAll(bands.removeAt(bandYIndex))

        if(bandXIndex > bandYIndex)
            bandXIndex -= 1

        for(spirit in bands[bandXIndex])
            spiritEntryCount[spirit] = spiritEntryCount.getOrDefault(spirit, 1) + 1
    }

    File("src/Algorithms/september2023/sixthTask/output.txt").bufferedWriter().use { writer ->
        for(question in questions){
            val x = question[1]
            when {
                question[0] == 1 -> {
                    val y = question[2]
                    bandsUnion(x,y)
                }

                question[0] == 2 -> {
                    val y = question[2]
                    getBandsIndexes(x,y)

                    if(bandXIndex == bandYIndex)
                        writer.appendLine("YES")
                    else
                        writer.appendLine("NO")
                }

                else -> writer.appendLine(spiritEntryCount[x].toString())
            }
        }
    }
}