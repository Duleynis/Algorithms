package Algorithms.september2023.thirdTask
import java.io.BufferedReader
import java.io.File

fun main(){
    val currentCardSeq : List<Int>
    val winningCardSeq : List<Int>

    File("src/Algorithms/september2023/thirdTask/test2.txt").bufferedReader().use { reader: BufferedReader ->
        reader.readLine()

        currentCardSeq = reader.readLine()
            .split(" ")
            .map { it.toInt() }

        winningCardSeq = reader.readLine()
            .split(" ")
            .map { it.toInt() }

        if (currentCardSeq.groupingBy { it }.eachCount() == winningCardSeq.groupingBy { it }.eachCount()) {
            var startSectionIndex : Int = -999
            for(i in 0 until currentCardSeq.size){
                if(currentCardSeq[i] != winningCardSeq[i]){
                    startSectionIndex = i
                    break
                }
            }

            if(startSectionIndex == -999){
                if(currentCardSeq.zipWithNext().all { it.first <= it.second }){
                    println("YES")
                    return
                }
                println("NO")
                return
            }

            var endSectionIndex = currentCardSeq.size - 1
            for(i in currentCardSeq.size - 1 downTo 0){
                if(currentCardSeq[i] != winningCardSeq[i]){
                    endSectionIndex = i
                    break
                }
            }

            if(currentCardSeq.subList(startSectionIndex, endSectionIndex + 1).sorted() == winningCardSeq.subList(startSectionIndex, endSectionIndex + 1))
                println("YES")
            else
                println("NO")
        }
        else
            println("NO")
    }
}