import kotlin.math.pow

fun main() {
//  1 val n = readln().toInt()
//    val k = readln().toInt()
//    for (i in 1..n) {
//        println("i = $i")
//    }


    //for(i in n downTo 1){
    //    println(i)
    //}


//
// 2   val a = readln().toInt()
//    val b = readln().toInt()
//
//    var count = 0
//    for(i in a..b){
//        println("$i")
//        count++
//    }
//    println("\nChiqarilgan sonlar soni: $count")


    //3 val a = readln().toInt()
    // val b = readln().toInt()
    // var count = 0
    // for(i in b-1 downTo a +1) {
    //     println("$i")
    //     count++
    // }
    // println("\nChiqarilgan sonlar soni $count")


    //4  val price = readln().toDouble()
    //for(i in 1..10) {
    //    println("$i kg konfeta teng ${i * price}")
    //}


    //5 val price = readln().toDouble()
    //for(i in 1 .. 10) {
    // val k = i / 10.0
    //println("$k konfeta teng ${k  * price} ")
    //}


    // 6  val price = readln().toDouble()
    //for(i in 12..20 step 2) {
    //  val k = i / 10.0
    //println("$k konfeta teng ${k * price}")
    //}


    // 7  val a = readln().toInt()
    // val b = readln().toInt()
    // var count = 0
    // for(i in a..b  ) {
    //      count += i
    //  }
    //  println(count)


    //8  val a = readln().toInt()
    // val b = readln().toInt()
    // var count = 1
    //  for(i in a..b ) {
    //     count *=i
    //  }
    //  println(count)


    // 9 val a = readln().toInt()
    //val b = readln().toInt()
    //var count = 0
    //for(i in a..b ) {
    //  count += i * i
    //}
    //println(count)


    // допол val a = readln().toInt()
    //  val b = readln().toInt()
    //  var count = 0
    //  for(i in a..b ) {
    //      count += i
    //  }
    //  println(count)


    //допол  val n = readln().toInt()
    // var jup = 0
    // var taq = 0
    // for(i in 1..n ) {
    //     if(i % 2 == 0) {
    //         jup += i
    //     }  else if (i % 2 == 1){
    //         taq += i
    //     }
    // }
    // println(" $jup jup sanlar kosindisi , $taq taq sanlar kosindisi")


    //10  val n = readln().toInt()
    //  var summa = 0.0
    //  for(i in 1..n ) {
    //      summa += 1.0 / i
    //  }
    //  println("$summa kosindisi")


    //11  val n = readln().toInt()
    //  var summa = 0.0
    //  for(i in 0..n ) {
    //      summa += (n + i) * (n + i)
    //  }
    //  println("$summa qosimtasi")


    //12   val n = readln().toInt()
    //   var summa = 1.0
    //   for(i in 1..n) {
    //       val k = (i + 10) / 10.0
    //       summa *= k
    //   }
    //   println("$summa sonlar kopaytmasi")


    // val n = readln().toInt()
    //  var summa = 0.0
    //  for(i in 1..n ) {
    //      summa = (-1.0).pow(i + 1) * (10 + i) /10
    //  }
    //  println("$summa sanlar qosindisi")


    //14  val n = readln().toInt()
    //  var s = 0
    //  for(i in 1..2*n - 1  step 2)   {
    //      s += i
    //      println(s)
    //  }


    //15   val a = readln().toInt()
    //   val n = readln().toInt()
    //   var power = 1.0
    //   for(i in 1..n ) {
//        power *= a
//
//    }
//    println("natiyje: a ^ n $power")


    //16   val a = readln().toInt()
    //   val n = readln().toInt()
    //   var power = 1.0
    //   for(i in 1..n)  {
    //        power *= a
    //
    //        println("результат: a^n $power")
    //    }


//17    val n = readln().toInt()
//    val a = readln().toInt()
//    var power = 1.0
//    var summa = 0.0
//    for(i in 1..n ) {
//        power *= a
//        println("степень : a^n $power")
//        summa += power
//    }
//    println("сумма : $summa ")


//18    val n = readln().toInt()
//    val a = readln().toInt()
//    var power = 1.0
//    var s = 0.0
//    for(i in 0.. n) {
//        s += (-1.0).pow(i) * power
//        power *= a
//        println("степень: a^n $power")
//    }


//19    val n = readln().toInt()
//    var power = 1
//    for(i in 1..n ) {
//        power *= i
//    }
//    println("n faktorial soni $power ga teng")


//20    val n = readln().toInt()
//    var power = 1
//    var summa = 0
//    for(i in 1..n ) {
//        power *= i
//        summa += power
//    }
//    println("sanlardin faktoeial kosindisi $summa ga ten")


//21    val n = readln().toInt()
//    var s = 1.0
//    var factorial = 1.0
//    for(i in 1..n ) {
//        factorial *= i
//        s += 1.0/factorial
//    }
//    println("summasi : $s")


//22    val n = readln().toInt()
//    val x = readln().toInt()
//    var factorial = 1.0
//    var s = 1.0
//    var p = 1.0
//    for(i in 1..n ) {
//        factorial *= i
//        p *= x
//        s += p / factorial
//    }
//    println("summasi $s")


//29    val a = readln().toDouble()
//    val b = readln().toDouble()
//
//    val n = readln().toInt()
//    var k = (b-a)/n
//    var last = a
//    for(i in 1..n ){
//        last += k
//        println("1st last $last")
//        last = i * k + a
//        println("2nd last $last")
//
//    }


//30    val a = readln().toDouble()
//    val b = readln().toDouble()
//    val n = readln().toInt()
//    val k = (b-a)/n
//    var  last = a
//
//    for(i in 0..n ){
//        val x = a + i * k
//        val f = 1 - Math.sin(x)
//        println("x = $x   F(x) = $f")
//    }


//31    var a = 2.0
//    val n = readln().toInt()
//    println(a)
//    for(i in 1..< n ) {
//        var aNew = 2 + 1 / a
//        println(aNew)
//        a = aNew
//    }


//32    var a = 1.0
//    val n = readln().toInt()
//    println(a)
//    for(i in 1..< n ) {
//        var aNew = (a + 1) / i
//        println(aNew)
//        a = aNew
//    }


//33
//    var n =readln().toInt()
//    var f1 = 1
//    var f2 = 1
//    println("$f1 , $f2")
//
//    for(i in 3..n) {
//        val f3 = f1 + f2
//        println(f3)
//        f1 = f2
//        f2 = f3
//
//    }


//34    var a1 = 1.0
//    var a2 = 2.0
//    println("$a1  $a2")
//    val n = readln().toInt()
//    for(i in 3..n) {
//        val a3 = (a1 + (2 * a2)) /3
//        println(a3)
//        a1 = a2
//        a2 = a3
//    }


//35    var a1 = 1
//    var a2 = 2
//    var a3 = 3
//    println("$a1 ,$a2 , $a3")
//    val n = readln().toInt()
//    for(i in 4..n ) {
//        val a4 = a3 + a2 - 2*a1
//        println(a4)
//        a1 = a2
//        a2 = a3
//        a3 = a4
//    }




// 36   var n = readln().toInt()
//    var k = readln().toInt()
//    var sum = 0
//    for(i in 1..n ) {
//        var p = 1
//        for(u in 1..k ) {
//            p *= i
//        }
//
//        sum += p
//        println(sum)
//
//    }




// 37   var n = readln().toInt()
//    var sum = 0
//    for(i in 1..n ) {
//        var p = 1
//        for(u in 1..i  ) {
//            p *= i
//        }
//
//        sum += p
//        println(sum)
//
//    }




// 38   val n = readln().toInt()
//    var sum = 0
//    var m = n
//    for(i in 1..n ) {
//        var p = 1
//        for(u in 1..m ) {
//            p *= i
//        }
//        sum += p
//        m--
//        println(sum)
//    }





// 39   val a = readln().toInt()
//    val b = readln().toInt()
//    for(i in a .. b){
//        for(j in 1..i){
//            print("$i ")
//        }
//        println()
//    }



// 40
//    val a = readln().toInt()
//    val b = readln().toInt()
//    var k = 1
//    for(i in a..b ) {
//        for(j in 1..k ) {
//            print("$i ")
//        }
//        k++
//        println()
//


   val a=5
    println(a)




}
















