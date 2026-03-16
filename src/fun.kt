import java.util.Scanner
import java.util.function.IntToDoubleFunction
import kotlin.math.abs
import kotlin.math.pow
import kotlin.math.sqrt

//fun main() {
//    salemBeriw("Gozzal")
//
//    salemBeriw()
//}
//fun salemBeriw(adam: String = "Shaxsanem") {
//    println("Salam brat $adam!")
//}



//1fun main() {
//    val input = Scanner(System.`in`)
//    repeat(5) {
//        powerA3(input.nextDouble())
//    }
//}
//
//fun powerA3(n: Double) {
//    val dareje = n.pow(3)
//    println("$n ^ 3 = $dareje")
//}


//void - kaytarmaydi
//Int  - kaytaradi
//return -

//fun main() {
//    val input = Scanner(System.`in`)
//    println(powerA32(12.0))
//}
//fun powerA32(n: Double): Double{
//    val dareje = n.pow(3)
//    return dareje
//}


//2fun main() {
//    val input = Scanner(System.`in`)
//    repeat(3) {
//        powerA234(input.nextDouble())
//    }
//}
//
//fun powerA234(n: Double) {
//    var p = n
//    for(i in 2 .. 4) {
//        p *= n
//        println("$n ^ $i = $p")
//    }


//3fun main() {
//    val a = 4.0
//    val b = 9.0
//    val c = 8.0
//    val d = 11.0
//    val arifmetik = DoubleArray(1)
//    val geometrik = DoubleArray(1)
//    MEAN(a,b, arifmetik,geometrik)
//    println("A va B :Arifmetik = ${arifmetik[0]}")
//    println("Geometrik = ${geometrik[0]}")
//
//
//    MEAN(a,c, arifmetik,geometrik)
//    println("A va C :Arifmetik = ${arifmetik[0]}")
//    println("Geometrik = ${geometrik[0]}")
//
//
//    MEAN(a,d, arifmetik,geometrik)
//    println("A va D :Arifmetik = ${arifmetik[0]}")
//    println("Geometrik = ${geometrik[0]}")
//}
//
//fun MEAN(a: Double, b:Double, arifmetik:DoubleArray, geometrik: DoubleArray) {
//    arifmetik[0] = (a+b)/ 2
//    geometrik[0] = sqrt(a*b)
//}


//4fun main() {
//    val a1 = 7.0
//    val a2 = 10.0
//    val a3 = 14.0
//    val perimetr = DoubleArray(1)
//    val yuzasi = DoubleArray(1)
//    Triangle(a1, perimetr, yuzasi)
//    println("1-uchburchak: P = ${perimetr[0]}, S = ${yuzasi[0]}")
//
//    Triangle(a2, perimetr, yuzasi)
//    println("2-uchburchak: P = ${perimetr[0]}, S = ${yuzasi[0]}")
//
//    Triangle(a3, perimetr, yuzasi)
//    println("3-uchburchak: P = ${perimetr[0]}, S = ${yuzasi[0]}")
//}
//fun Triangle(a: Double, perimetr:DoubleArray, yuzasi:DoubleArray ) {
//    perimetr[0] = 3 * a
//    yuzasi[0] = (sqrt(3.0) / 4) *a *a
//}


//5fun main() {
//    val x1 = 2.0
//    val x2 = 8.0
//    val y1 = 3.0
//    val y2 = 7.0
//    val p = DoubleArray(1)
//    val s = DoubleArray(1)
//    RectPS(x1,x2,y1,y2 ,p ,s )
//    println("P = ${p[0]}")
//    println("S = ${s[0]}")
//}
//fun RectPS(x1: Double,x2: Double, y1: Double, y2: Double, p: DoubleArray, s : DoubleArray) {
//    val a = abs(x2 - x1)
//    val b = abs(y2 - y1)
//    p[0] = 2 * (a + b)
//    s[0] = a * b
//}

fun main() {
    val input = Scanner(System.`in`)
 //6   digitalSum(456)
}
//7
fun InventDigit(a: Int, b: Int, c: Int) {

}



//6
fun digitalSum(n: Int) {
    var m = n
    var s = 0
    var count = 0
    while( m > 0) {
        s += m % 10
        m /= 10
        count++
    }
    println(s)
    println(count)
}

