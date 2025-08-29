package Algorithms.september2023.fifthTask
import java.io.File

fun main(){
    val cityCount : Int
    val listEdges : MutableList<Triple<Int, Int, Int>> = mutableListOf()

    File("src/Algorithms/september2023/fifthTask/test5.txt").bufferedReader().use { reader ->
        val firstLine = reader.readLine().split(" ").map { it.toInt() }
        cityCount = firstLine[0]

        while(true){
            reader.readLine()?.let { it ->
                val line = it.split(" ").map { it.toInt() }
                listEdges.add(Triple(line[0] - 1,line[1] - 1,line[2]))
            } ?: break
        }
    }

    //1.Definition of states (actually, connectivity components)
    val parent = (0..cityCount - 1).toMutableList()
    val rank = MutableList(cityCount) { 0 }
    fun find(city : Int) : Int{
        if(parent[city] != city)
            parent[city] = find(parent[city])
        return parent[city]
    }

    fun union(firstCity : Int, secondCity : Int) : Boolean{
        val rootFirst = find(firstCity)
        val rootSecond = find(secondCity)
        if(rootFirst == rootSecond)
            return false

        when{
            rank[rootFirst] < rank[rootSecond] -> parent[rootFirst] = rootSecond
            rank[rootFirst] > rank[rootSecond] -> parent[rootSecond] = rootFirst
            else -> {
                rank[rootFirst] += 1
                parent[rootSecond] = rootFirst
            }
        }
        return true
    }

    //2.The Kruskal algorithm
    val spanningForest : MutableList<Int> = mutableListOf()
    listEdges.sortByDescending { it.third }
    for(edges in listEdges){
        if(union(edges.first,edges.second))
            spanningForest.add(edges.third)
    }

    File("src/Algorithms/september2023/fifthTask/output.txt").bufferedWriter().use { writer ->
        writer.write((spanningForest.min() - 1).toString())
    }
}