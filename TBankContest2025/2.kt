package TBankContest2025

fun main(){
    var t = readln().toInt()
    val tests : MutableList<MutableList<Int>> = mutableListOf()
    while(t > 0){
        readln()
        tests.add((readln().split(" ").map { it.toInt() }).toMutableList())
        t -= 1
    }

    for(test in tests){
        test.sort()
        val maxElement = test.size - 1
        var count = 1
        for(i in 0 until test.size){
            val difference = test[maxElement] - test[i]
            test[i] += difference
            count += difference
        }
        if(count % 2 == 0)
            println("First")
        else
            println("Second")
    }
}