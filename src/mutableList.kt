import java.util.Scanner

fun main() {
    val input = Scanner(System.`in`)
//    val oA = mutableListOf<Int>(4, 100, 23, 6)
//    oA.add(6)
//    println(oA)
//    oA.add(0,6)
//    println(oA)
//    oA.remove(6)
//    println(oA)
//    oA.removeAt(1)
//    println(oA)


//90    val n = input.nextInt()
//    val m = MutableList(n){input.nextInt()}
//    val k = input.nextInt()
//    m.removeAt(k)
//    println(m)


//90    val n = input.nextInt()
//    val m = mutableListOf<Int>()
//    for(i in 0 until n) {
//        m.add(input.nextInt())
//    }
//    val k = input.nextInt()
//    m.removeAt(k)
//    println(m)


//91    val n = input.nextInt()
//    val m = MutableList(n){input.nextInt()}
//    val k = input.nextInt()
//    val l = input.nextInt()
//    for(i in l downTo k) {
//        m.removeAt(i)
//    }
//    println(m)


//92    val n = input.nextInt()
//    val m = MutableList(n){input.nextInt()}
//    for(i in n-1 downTo 0) {
//         if(m[i] % 2 == 1)   m.remove(m[i])
//    }
//    println("$m,")
//    print(m.size)


//93    val n = input.nextInt()
//    val m = MutableList(n){input.nextInt()}
//    var k = n -1
//    if(k % 2 == 1) k--
//    for(i in k downTo 0 step 2) {
//        m.removeAt(i)
//    }
//    println("$m,")
//    print(m.size)


//94    val n = input.nextInt()
//    val m = MutableList(n){input.nextInt()}
//    var k = n -1
//    if(k % 2 == 0) k--
//    for(i in k downTo 0 step 2) {
//        m.removeAt(i)
//    }
//    println("$m,")
//    print(m.size)


//95    val n = input.nextInt()
//    val m = MutableList(n){input.nextInt()}
//    var i = 1
//    while(i < m.size) {
//        if(m[i] ==m[i -1]) m.removeAt(i)
//        else i++
//    }
//    println(m)


//96    val n = input.nextInt()
//    val m = MutableList(n) { input.nextInt() }
//    var i = 0
//    while(i < m.size) {
//        var j = i + 1
//        while (j < m.size) {
//            if (m[i] == m[j]) {
//                m.removeAt(j)
//            } else j++
//        }
//        i++
//    }
//    println(m)

    val n = input.nextInt()
    val m = MutableList(n)  {input.nextInt()}
    var i = 0


}