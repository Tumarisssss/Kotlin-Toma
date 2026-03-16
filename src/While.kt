import java.util.Scanner
import kotlin.math.sqrt

fun main() {
    val input = Scanner(System.`in`)

    //a % b   a / b

    /*var a = readln().toInt()
    val b = input.nextInt()
    val c = a
    var i = 0
    while (a >= b){
        a -= b
        i++
    }

    println("$c % $b = $a, $i")*/

//1    var a = readln().toInt()
//    val b = input.nextInt()
//    val c = a
//    while (a>=b) {
//        a-=b
//    }
//    println("$c % $b =$a")


//2    var a = readln().toInt()
//    val b = input.nextInt()
//    val c = a
//    var i = 0
//    while (a>=b) {
//        a-=b
//        i++
//    }
//    println("$c / $b = $i")


//3    var N = readln().toInt()
//    val K = input.nextInt()
//    val c = N
//    var i = 0
//    while(N>=K) {
//        N-=K
//        i++
//    }
//    println("$c / $K = $i butun qismi, $c % $K = $N qoldiq")


//4    val n = readln().toInt()
//    var p = 1
//    while(p<n) {
//        p*= 3
//    }
//    if(p==n) println("Darejesi")
//    else println("Darejesi emes")


    5
    /* val n = readln().toInt()
     var p = 1 //2^0
     var i = 0
     while(p<n) {
         p*=2
         i++
     }
     if(p==n) println("darejesi $i")
     else println("Darejesi emes")*/


//6
//    val n = readln().toInt()
//    var p = 1
//    var x = n
//    while (x > 0) {
//        p *= x
//        x -= 2
//    }
//    println(p)


//7    val n = readln().toInt()
//        //k ^ k > n
//    var k = 1
//    while(k * k <= n){
//        k++
//    }
//    println(k)


//8    val n = readln().toInt()
//    var k = 1
//    while(k*k <= n) {
//        k++
//    }
//    println(k - 1)


//9    val n = readln().toInt()
//    var p = 1
//    var k = 0
//    while(p<n){
//        p*=3
//        k++
//    }
//    println(k)


//10    val n = readln().toInt()
//    var p = 1
//    var k = 0
//    while(p <= n) {
//        p*=3
//        k++
//    }
//    println(k-1)


//10    val n = readln().toInt()
//    var k = 0
//    var p = 1
//
//    while (p * 3 <= n) {
//        p *= 3
//        k++
//    }
//    println("$p, $k")


//11   val n = readln().toInt()
//    var k = 0
//    var s = 0
//    while(s < n){
//       k++
//       s +=k
//    }
//    println("eng kichik k soni $k , 1 dan k gacha bolgan yigindi $s")


//12    val n = readln().toInt()
//    var k = 0
//    var s = 0
//
//    while(s <= n) {
//        k++
//        s +=k
//    }
//    println("eng katta k soni ${k-1}, 1 dan k gacha sonlar yigindisi ${s-k}")


//13    val a = readln().toDouble()
//    var k = 0.0
//    var s = 0.0
//
//    while(s  < a) { //s = a || s < a
//        k++
//        s += 1 / k
//    }
//    println("eng kichik k soni $k, 1 dan k gacha sonlar yigindisi $s ")


//14   val a = readln().toDouble()
//    var k = 1.0
//    var s = 0.0
//    while(s + 1.0 / k <= a) {
//        k++
//        s+= 1 / k
//    }
//    println("eng katta k soni $k, 1 dan k gacha sonlar yigindisi $s")



//
//15    val S = readln().toDouble() //100
//    val p = readln().toInt() // 10
//
//    var banktegiPul = S //100
//    var m = 0
//
//    while(banktegiPul <= 2 * S){ //200+
//        banktegiPul += S * p / 100
//        m++
//    }
//    println("$m dan keyin, hasil bolgam ahsha $banktegiPul")


//16    val km = 10.0
//    val p = readln().toInt()
//    var d = 1
//    var allDistance = km
//    while(allDistance <= 200){
//        allDistance += allDistance * p / 100
//        d++
//    }
//    println("$d, $allDistance")


//17    var n = readln().toInt()
//    val m = input.nextInt()
//    val c = n
//    var i = 0
//    while (n>=m) {
//        n-=m
//        i++
//    }
//    println("$c % $m = $n  $c / $m = $i")

    //1234 - 4321

//18    var n = readln().toInt()3
//    var tazaSan = 0
//    while(n > 0){
//        val k = n % 10
//
//        tazaSan = tazaSan * 10 + k
//
//        n /= 10
//
//        //7894 4 789 9 78  8 7 7 0
//        println("$k $n")
//        println(tazaSan)
    //}

//18    var n = readln().toInt()
//    var tazaSan = 0
//    while (n > 0) {
//        val k = n % 10
//
//        tazaSan = tazaSan * 10 + k
//
//        n /= 10
//    }
//    println(tazaSan)


//19    var n = readln().toInt()
//    var s = 0
//    var counter = 0
//    while ( n > 0) {
//        val k = n%10
//        s += k
//        counter++
//        n /= 10
//        println(n)
//    }
//    println("$s $counter")

//
//20    var n = readln().toInt()
//    var counter2 = 0
//    while (n > 0) {
//        if (n % 10 == 2) counter2++
//        n /= 10
//    }
//
//    if(counter2 > 0) println("$counter2 dana 2 sani bar")
//    else println("not")



//21    var n = readln().toInt()
//    var counter = 0
//    while(n > 0) {
//        if(n%2==1) counter++
//        n/=10
//    }
//    if(counter > 0) println("$counter dana taq san bar")
//    else println("taq san joq")



//Prime numbers // 2 3 => 9 = 3 * 3   13-26 = 13 * 2

    //
//
//    val n = readln().toInt()
//    val Korenn = sqrt(n.toDouble()).toInt()
//    var i = 2
//    while(i <= Korenn) {
//        if(n%i == 0) {
//            break
//        }
//        i++
//    }
//    println(i==Korenn +1)
//        allDistance += allDistance * p / 100


//3    val S = readln().toInt() //100
//    val p = readln().toInt() // 10
//    var banktegiPul = S //100
//    var m = 0
//
//    while(banktegiPul <= 10000000){ //200+
//        banktegiPul += banktegiPul * p / 100
//        m++
//    }
//    println("$m dan keyin, hasil bolgam ahsha $banktegiPul")



//2    val a = readln().toInt()
//    val b = readln().toInt()
//    if(a>b) {
//        val c = a-b
//        println("$c ular orasidagi masofa")
//    } else {
//        val d = b-a
//        println("$d ular orasi")
//    }



//    println("введите N")
//    val n = readln().toInt()
//    var factorial = 1
//
//    if(n>=1) {
//        for(i in 1..n) {
//            factorial *= i
//        }
//    }
//    println("$factorial n soni factoriali")

//
//4    println("введите 2 числа")
//    val a = readln().toInt()
//    val b = readln().toInt()
//    if(a-b<=5 && b-a<=5) println("Yaqin")
//    else println("Uzoq")


//
//    println("введите два числа")
//    val a = readln().toInt()
//    val b = readln().toInt()
//    val с = readln()
//    val result = when(с) {
//        "+" -> a+b
//        "-" -> a-b
//        "*" -> a*b
//        "/" -> a/b
//        else -> "Enter another opp"
//    }
//    println(result)

//    println("введите три числа")
//    val a = readln().toInt()
//    val b = readln().toInt()
//    val c = readln().toInt()
//    var max = c
//    var min = a
//    if(a>b && a>c) {
//        max = a
//    } else if(b>a && b>c) {
//        max = b
//    }
//    if(b<a && b<c) {
//        min = b
//    } else if(c<a && c<b) {
//        min = c
//    }
//    println("middle ${(a+b+c)-(min+max)} ")

//
//    println("введите числo")
//    val n = readln().toInt()
//    for(i in 1..10) {
//        println("$n * $i = ${n*i}")









}




































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































