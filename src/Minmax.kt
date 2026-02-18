import java.util.Scanner

fun main() {
    //Int - putin  -2^31 --> 2^31-1
    //Long - putin san  -2^63 ---> 2^63 - 1
    // Float  - h  -2^31 --> 2^31-1  1.2 8.0 -8.0
    //Double - haqiyqiy -2^63 ---> 2^63 - 1

///////////////////////////////////////////////
//    val input = Scanner(System.`in`)
//    var min = Int.MAX_VALUE
//    var max = Int.MIN_VALUE
//    val n = input.nextInt()
//    repeat(n){ pishiq ->
//        println(pishiq + 1)
//        val x = input.nextInt()
//        if(x > max) max = x
//
//        if(x < min) min = x
//    }
//    println("$min\n$max")
//////////////////////////////////////////////


    //    repeat(n){
//        val a = input.nextInt()
//        val b = input.nextInt()
//
//        val s = a*b
//        if(s < min) min=s
//    }
//    println(min)

//    repeat(n){
//        val a = input.nextInt()
//        val b = input.nextInt()
//
//        val s = a*b
//        if(s < min) min=s
//    }
//    println(min)

//3/2    val input = Scanner(System.`in`)
//    var min = Int.MAX_VALUE
//    var max = Int.MIN_VALUE
//    val n = input.nextInt()
//    repeat(n)
//    {
//        val a = input.nextInt()
//        val b = input.nextInt()
//
//        val s = a*b
//        if(s < min) min=s
//        if(s > max) max = s
//    }
//    println("$min\n$max")

//
//2    val input = Scanner(System.`in`)
//    var min = Int.MAX_VALUE
//    val n = input.nextInt()
//    repeat(n) {
//        val a = input.nextInt()
//        val b = input.nextInt()
//        val s = a*b
//        if(s < min) min = s
//    }
//    println("eng kichik yuzasi $min")


//3    val input = Scanner(System.`in`)
//    var max = Int.MIN_VALUE
//    val n = input.nextInt()
//    repeat(n) {
//        val a = input.nextInt()
//        val b = input.nextInt()
//        val s = a*b
//        if(s > max) max = s
//    }
//    println("eng katta yuzasi $max")


//4    val input = Scanner(System.`in`)
//    var min = Int.MAX_VALUE
//    val n = input.nextInt()
//    var minIndex = 1
//
//    repeat(n) { i ->
//        val x = input.nextInt()
//        if(x < min) {
//            min = x
//            minIndex = i + 1
//        }
//    }
//    println("eng kichik element $minIndex")


//5    val input = Scanner(System.`in`)
//    var max = Int.MIN_VALUE
//    val n = input.nextInt()
//    var maxIndex = 1
//    repeat(n ) { i ->
//        val m = input.nextInt()
//        val v = input.nextInt()
//        val d = m/v
//        if(d > max) {
//            max = d
//            maxIndex = i +1
//        }
//    }
//    println("Eng katta zichlik $maxIndex")

//6    val input = Scanner(System.`in` )
//    val n = input.nextInt()
//    var max = Int.MIN_VALUE
//    var min = Int.MAX_VALUE
//    var maxIndex = 0
//    var minIndex = 0
//    for(i in 1..n ) {
//        val x = input.nextInt()
//        if(x >= max) {
//            max = x
//            maxIndex = i
//        }
//        if(x < min){
//            min = x
//            minIndex = i
//        }
//
//    }
//    println("$minIndex $maxIndex")


//7    val input = Scanner(System.`in` )
//    val n = input.nextInt()
//    var max = Int.MIN_VALUE
//    var min = Int.MAX_VALUE
//    var maxIndex = 0
//    var minIndex = 0
//    for(i in 1..n ) {
//        val x = input.nextInt()
//        if(x > max) {
//            max = x
//            maxIndex = i
//        }
//        if(x <= min){
//            min = x
//            minIndex = i
//        }
//
//    }
//    println("$minIndex $maxIndex")


//8    val input = Scanner(System.`in` )
//    val n = input.nextInt()
//    var min = Int.MAX_VALUE
//    var minIndex2 = 0
//    var minIndex1 = 0
//    for(i in 1..n ) {
//        val x = input.nextInt()
//        if(x < min) {
//            min = x
//            minIndex1 = i
//        }
//        if(x == min){
//            minIndex2 = i
//        }
//
//    }
//    println("$minIndex1 $minIndex2")


//9    val input = Scanner(System.`in` )
//    val n = input.nextInt()
//    var max = Int.MIN_VALUE
//    var maxIndex2 = 0
//    var maxIndex1 = 0
//    for(i in 1..n ) {
//        val x = input.nextInt()
//        if(x > max) {
//            max = x
//            maxIndex1 = i
//        }
//        if(x == max){
//            maxIndex2 = i
//        }
//
//    }
//    println("$maxIndex1 $maxIndex2")


//10    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    var max = Int.MIN_VALUE
//    var maxIndex= 0
//    var min = Int.MAX_VALUE
//    var minIndex = 0
//
//    for (i in 1..n) {
//        val x = input.nextInt()
//        if(x > max ) {
//            max = x
//            maxIndex = i
//        }
//        if(x < min) {
//            min = x
//            minIndex = i
//        }
//    }
//    if(minIndex < maxIndex) {
//        println("$min ekstremal sani $minIndex bolip turipti ")
//    } else {
//        println("$max ekstremal sani $maxIndex bolip turipti")
//    }


//11    val input = Scanner(System.`in` )
//    val n = input.nextInt()
//    var max = Int.MIN_VALUE
//    var maxIndex = 0
//    var min = Int.MAX_VALUE
//    var minIndex = 0
//
//    for(i in 1..n ) {
//        val x = input.nextInt()
//        if(x > max) {
//            max = x
//            maxIndex = i
//        }
//        if(x < min ){
//            min = x
//            minIndex = i
//        }
//
//    }
//
//    //1 3 6 9 10 1 minI = 1 maxI = 5
//    if(minIndex > maxIndex){
//        println("$min $minIndex")
//    } else {
//        println("$max $maxIndex")
//    }



//12    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    var min = Int.MAX_VALUE
//    for (i in 1..n) {
//        val x = input.nextInt()
//        if (x < min && x > 0) {
//            min = x
//        }
//    }
//
//    if(min == Int.MAX_VALUE) println(0)
//    else println(min)
//


//13    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    var max = Int.MIN_VALUE
//    var maxIndex = 0
//    for (i in 1..n) {
//        val x = input.nextInt()
//        if ( var input = Scanner(System. `in`)
    //        (x> max && x % 2 == 1) {
//            max = x
//            maxIndex = i
//        }
//    }
//    if(maxIndex == 0) println(0)
//    else println(maxIndex)


//14    var input = Scanner(System. `in`)
//    val b = readln().toInt()
//    var max = Int.MIN_VALUE
//    var maxbIndex = 0
//    for(i in 1..10) {
//        val x = input.nextInt()
//        if(x > b && maxbIndex == 0) {
//            maxb = x
//            maxbIndex = i
//        }
//    }
//    if(maxb == 0) println("00")
//    else println(maxbIndex)


//15    var input = Scanner(System. `in`)
//    val b = readln().toInt()
//    val c = readln().toInt()
//    var max = Int.MIN_VALUE
//    var maxIndex = 0
//    for(i in 1..10) {
//        val x = input.nextInt()
//        if(x>b && x<c && x > max) {
//            max = x
//            maxIndex = i
//        }
//    }
//    if(max == 0) println("00")
//    else println("$maxIndex")


//16    var input = Scanner(System. `in`)
//    val n = input.nextInt()
//    var min = Int.MAX_VALUE
//    //5 6 9  4 5  7 8 1
//    var minNIndex = 0
//    for(i in 1..n) {
//        val x = input.nextInt()
//        if(x < min ) {
//            min = x
//            minNIndex = i
//        }
//    }
//    println("birinchi uchragan eng kichik elementgacha bolgan sonlar soni ${minNIndex - 1}")


//17    var input = Scanner(System. `in`)
//    val n = input.nextInt()
//    var max = Int.MIN_VALUE
//    var maxIndex = 0
//    for(i in 1..n ) {
//        val x = input.nextInt()
//        if(x >= max) {
//            max = x
//            maxIndex = i
//        }
//    }
//    println("Oxirgi uchragan eng katta elementdan keyin kelgan sonlar soni ${n - maxIndex}")


//18    var input = Scanner(System.`in`)
//    val n = input.nextInt()
//    var max = Int.MIN_VALUE
//    var maxIndex1 = -1
//    var maxIndex2 = -1
//    repeat(n) { i ->
//        val x = input.nextInt()
//        if(x > max) {
//            max = x
//            maxIndex1 = i
//            maxIndex2 = i
//        } else if(x == max) {
//            maxIndex2 = i
//        }
//    }
//    if(maxIndex1 == maxIndex2) {
//        println(0)
//    } else {
//        println(maxIndex2 - maxIndex1 - 1)
//    }


//19    var input = Scanner(System. `in`)
//    val n = input.nextInt()
//    var min = Int.MAX_VALUE
//    var mincount = 0
//    repeat (n ) {
//        val x = input.nextInt()
//        if(x < min) {
//            min = x
//            mincount = 1
//        } else if(x == min) {
//            mincount++
//        }
//    }
//    println("$mincount")


//20    var input = Scanner(System. `in`)
//    val n = input.nextInt()
//    var min = Int.MAX_VALUE
//    var minCount = 0
//    var max = Int.MAX_VALUE
//    var maxCount = 0
//    repeat (n) {
//        val x = input.nextInt()
//        if(x < min) {
//            min = x
//            minCount = 1
//        } else if(x == min) {
//            minCount++
//        }
//        if(x < max ) {
//            max = x
//            maxCount = 1
//        } else if(x == max) {
//            maxCount++
//        }
//    }
//    println("число маленких чисел $minCount , число больших чисел $maxCount")

//21  var input = Scanner(System. `in`)
//    val n = input.nextInt()
//    var min = Int.MAX_VALUE
//    var minCount = 0
//    var max = Int.MIN_VALUE
//    var maxCount = 0
//    var sum = 0
//
//    repeat(n){
//        val x = input.nextInt()
//        sum += x
//        if(x < min) {
//            min = x
//            minCount = 1
//        } else if(x == min) {
//            minCount++
//        }
//
//        if(x > max) {
//            max = x
//            maxCount = 1
//        } else if(x == max) {
//            maxCount++
//        }
//    }
//    var ans = (sum - max*maxCount - min*minCount) - (n - minCount - minCount)
//    println(ans)


//22    var input = Scanner(System. `in`)
//    val n = input.nextInt()
//    var min1 = Int.MAX_VALUE
//    var min2 = min1
//    repeat(n ) {
//        val x = input.nextInt()
//        if(x < min1) {
//            min2 = min1
//            min1 = x
//        } else if(x < min2) {
//            min2 = x
//        }
//    }
//    println("$min1 $min2")


//23    var input = Scanner(System.`in`)
//    val n = input.nextInt()
//    var max1 = Int.MIN_VALUE
//    var max2 = max1
//    var max3 = max2
//    repeat(n) {
//        val x = input.nextInt()
//        if(x > max1) {
//            max3 = max2
//            max2 = max1
//            max1 = x
//        } else if(x > max2) {
//            max3 = max2
//            max2 = x
//        } else if(x > max3) {
//            max3 = x
//        }
//    }
//    println("$max1 $max2 $max3")



//24    var input = Scanner(System.`in`)
//    val n = input.nextInt()
//    var maxSum = Int.MIN_VALUE
//    var aldingi = 0
//    for(i in 1..n) {
//        val x = input.nextInt()
//        if(i != 1) {
//            aldingi += x
//            if(aldingi > maxSum) {
//                maxSum = aldingi
//            }
//        }
//        aldingi = x
//    }
//    println(maxSum)



//25    var input = Scanner(System.`in`)
//    val n = input.nextInt()
//    var minMULT = Int.MAX_VALUE
//    var aldingi = 0
//    var index1 = 0
//    var index2 = 0
//    for(i in 1..n) {
//        val x = input.nextInt()
//        if(i != 1) {
//            aldingi *= x
//            if(aldingi < minMULT) {
//                minMULT = aldingi
//                index2 = i
//                index1 = i - 1
//            }
//        }
//        aldingi = x
//    }
//    println("$minMULT  \n$index1, $index2")

    //6 7 8 9 0 0 3
    /*var input = Scanner(System.`in`)
    val n = input.nextInt()
    var count = 0
    var juwap = 0
    var last = 0
    repeat(n){
        val x = input.nextInt()

        if(it == 0 && x % 2 == 0){
            count++
        } else {
            if(x % 2 == 0){
                if(last % 2 == 0){
                    count++
                } else {
                    count = 1
                }
            }
        }

        last = x
    }*/

















}











































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































































