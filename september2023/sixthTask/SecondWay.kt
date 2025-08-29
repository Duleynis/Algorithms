package Algorithms.september2023.sixthTask

import java.io.File

fun main(){
    val parent : MutableList<Int>
    val rank : MutableList<Int>
    val cnt : MutableList<Int>

    val questions : MutableList<List<Int>> = mutableListOf()
    File("src/Algorithms/september2023/sixthTask/test1.txt").bufferedReader().use { reader ->
        val firstLine = reader.readLine().split(" ").map { it.toInt() }
        val spiritCount = firstLine[0]

        parent = (0..spiritCount - 1).toMutableList()
        rank = MutableList(spiritCount) {0}
        cnt = MutableList(spiritCount) {1}

        while(true){
            reader.readLine()?.let { line ->
                val question = line.split(" ").map { it.toInt() }
                questions.add(question)
            } ?: break
        }
    }

    fun find(x : Int) : Int{
        if(parent[x] != x)
            parent[x] = find(parent[x])
        return parent[x]
    }

    fun union(x: Int, y : Int){
        val rootX = find(x)
        val rootY = find(y)

        if(rootX == rootY)
            return

        when{
            rank[rootX] < rank[rootY] ->{
                parent[rootX] = rootY
                cnt[rootX] -= cnt[rootY]
                cnt[rootY] += 1
            }
            rank[rootX] > rank[rootY] ->{
                parent[rootY] = rootX
                cnt[rootY] -= cnt[rootX]
                cnt[rootX] += 1
            }
            else -> {
                rank[rootX] += 1
                parent[rootY] = rootX
                cnt[rootY] -= cnt[rootX]
                cnt[rootX] += 1
            }
        }
    }

    fun getSpiritCnt(x: Int) : Int {
        if(parent[x] != x)
            return cnt[x] + getSpiritCnt(parent[x])
        return cnt[x]
    }

    File("src/Algorithms/september2023/sixthTask/output.txt").bufferedWriter().use { writer ->
        for(question in questions){
            val x = question[1] - 1
            when{
                question[0] == 1 ->{
                    val y = question[2] - 1
                    union(x,y)
                }

                question[0] == 2 -> {
                    val y = question[2] - 1
                    if(find(x) == find(y))
                        writer.appendLine("YES")
                    else
                        writer.appendLine("NO")
                }

                else -> writer.appendLine(getSpiritCnt(x).toString())
            }
        }
    }
}