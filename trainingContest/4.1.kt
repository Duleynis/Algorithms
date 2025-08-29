package Algorithms.trainingContest

fun main(){
    val firstLine = readln().split(" ").map { it.toInt() }
    var operationCount = firstLine[1]

    val startNumbers = readln().split(" ")
    val startSum = startNumbers.sumOf { it.toLong() }
    var endSum : Long = 0

    val numbersRanks : MutableMap<Int, MutableList<String>> = mutableMapOf()
    val zeros = listOf("", "0", "00", "000", "0000", "00000", "000000", "0000000", "00000000","000000000")
    for(number in startNumbers){
        for(digit in 0 until number.length){
            val numberRank = number.length - digit
            val listByRank = numbersRanks.getOrPut(numberRank) { mutableListOf() }
            listByRank.add(number[digit] + zeros[numberRank - 1])
        }
    }

    while(numbersRanks.keys.isNotEmpty() && operationCount != 0){
        val maxKey = numbersRanks.keys.max()
        val listByKey = numbersRanks.remove(maxKey)
        listByKey!!.sortBy { it.toInt() }

        for(number in 0 until listByKey.size){
            if(listByKey[number][0] != '9'){
                listByKey[number] = '9' +  listByKey[number].substring(1)
                operationCount -= 1

                if(operationCount == 0)
                    break
            }
            else
                break
        }
        endSum += listByKey.sumOf { it.toLong() }
    }

    for(list in numbersRanks.values){
        endSum += list.sumOf { it.toLong() }
    }

    println(endSum - startSum)
}