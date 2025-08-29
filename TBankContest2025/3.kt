package TBankContest2025

fun main(){
    readln()
    val numbers = readln().split(" ").map { it.toInt() }

    val sets : MutableList<Set<Int>> = mutableListOf()
    for(i in 0 until numbers.size - 1){
        sets.add(numbers.subList(i, numbers.size).toSet())
    }

    var count = 0L
    for(set in sets){
        count += set.size
    }
    count += sets[0].size
    val MOD = 1_000_000_007L
    println(count % MOD)
}