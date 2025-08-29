package Algorithms.september2023.thirdTask
import java.io.BufferedReader
import java.io.File

fun main(){
    val currentCardSeq : List<Int>
    val winningCardSeq : List<Int>

    File("src/Algorithms/september2023/thirdTask/test2.txt").bufferedReader().use { reader : BufferedReader ->
        reader.readLine()

        currentCardSeq = reader.readLine()
            .split(" ")
            .map { it.toInt() }

        winningCardSeq = reader.readLine()
            .split(" ")
            .map { it.toInt() }

        if(currentCardSeq.groupingBy { it }.eachCount() == winningCardSeq.groupingBy { it }.eachCount()){
            val firstNumberSection = mutableListOf<Int>()
            val secondNumberSection = mutableListOf<Int>()
            val intermidiateSection = mutableListOf<Int>()
            for(i in 0 until currentCardSeq.size){
                if(currentCardSeq[i] == winningCardSeq[i]){
                    if(firstNumberSection.isNotEmpty())
                        intermidiateSection.add(currentCardSeq[i])
                    continue
                }
                if(intermidiateSection.isEmpty()){
                    firstNumberSection.add(currentCardSeq[i])
                    secondNumberSection.add(winningCardSeq[i])
                }
                else{
                    firstNumberSection.addAll(intermidiateSection)
                    secondNumberSection.addAll(intermidiateSection)

                    firstNumberSection.add(currentCardSeq[i])
                    secondNumberSection.add(winningCardSeq[i])
                    intermidiateSection.clear()
                }
            }

            if(firstNumberSection.isEmpty()){
                if(currentCardSeq.sorted() == winningCardSeq){
                    println("YES")
                    return
                }
                println("NO")
                return
            }

            firstNumberSection.sort()
            if(firstNumberSection == secondNumberSection){
                println("YES")
                return
            }
            println("NO")
        }
        else
            println("NO")
    }
}