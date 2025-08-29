package TBankContest2025

fun main(){
    val stringNumber = readln()
    val number : MutableList<Int> = mutableListOf()

    for(digit in stringNumber){
        number.add(digit.digitToInt())
    }
    number.sort()

    if(number[0] == 0){
        for(digit in 1 until number.size){
            val subList = number.subList(digit,number.size)
            val minDigit = subList.min()
            if(minDigit != 0){
                number[0] = minDigit
                number[digit] = 0
                break
            }
        }
    }

    var result = ""
    for(digit in number){
        result += digit.toString()
    }
    println(result)
}