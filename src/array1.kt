import java.util.Scanner
import kotlin.math.abs

fun main() {
//    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val array1 = IntArray(n)
//
//    array1[0] = 1
//
//    for(i in 1 until n){
//        array1[i] = array1[i - 1] + 2
//    }
//    /*var k = 1
//
//    for(i in 0 until n){
//        array1[i] = k
//        k += 2
//    }*/
//
//    for (i in 0 until array1.size) {
//        print("${array1[i]} ")
//    }


    // 1 7 8 9 0 10
// birdey elementlerden ibarat izbe-izlik

// olshemi
//val array2 = intArrayOf(3, 7, 9, readln().toInt(), 4) //elementleri

//2 narse boladi, element ozi, index - 0 den baslanadi


//1    val input = Scanner(System. `in`)
//    val n = input.nextInt()
//    val array1 = IntArray(n)
//    array1[0] = 1
//    for(i in 1 until n) {
//        array1[i] = array1[i - 1] +2
//    }
//    for(i in 0 until array1.size ) {
//        print("${array1[i]} ")
//    }


//1    val input = Scanner(System. `in`)
//    val n = input.nextInt()
//    val array1 = IntArray(n)
//    var k = 1
//    for(i in 0 until n) {
//        array1[i] = k
//        k += 2
//    }
//    for(i in 0 until array1.size) {
//        print("${array1[i]} ")
//    }


//2    val input = Scanner(System. `in`)
//    val n = input.nextInt()
//    val array1 = IntArray(n)
//    var k = 1
//    for(i in 0 until n) {
//        array1[i] = k
//        k *= 2
//    }
//    for(i in 0 until array1.size) {
//        print("${array1[i]} ")
//    }


//3    val input = Scanner(System. `in`)
//    println("введите n-е число прогресси")
//    val n = input.nextInt()
//    val array1 = IntArray(n)
//    println("введите первый член")
//    var a = input.nextInt()
//    println("введите разность")
//    val d = input.nextInt()
//    for(i in 0 until n) {
//        array1[i] = a
//        a += d
//    }
//    for(i in 0 until array1.size) {
//        print("${array1[i]} ")
//    }


//4    val input = Scanner(System. `in`)
//    println("введите n-е число прогресси")
//    val n = input.nextInt()
//    val array1 = IntArray(n)
//    println("введите первый член")
//    var a = input.nextInt()
//    println("введите разность")
//    val d = input.nextInt()
//    for(i in 0 until n) {
//        array1[i] = a
//        a *= d
//    }
//    for(i in 0 until array1.size) {
//        print("${array1[i]} ")
//    }


//5    val input = Scanner(System. `in`)
//    val n = input.nextInt()
//    val array1 = IntArray(n)
//    array1[0] = 1
//    array1[1] = 1
//    for(i in 2 until n) {
//        array1[i] = array1[i - 1] + array1[i - 2]
//    }
//    for (i in 0 until array1.size) {
//        print("${array1[i]} ")
//    }


//6    val input = Scanner(System. `in`)
//    val n = input.nextInt()
//    val array1 = IntArray(n)
//    array1[0] = input.nextInt()
//    array1[1] = input.nextInt()
//    var sum = array1[0] + array1[1]
//    for(i in 2 until n) {
//        array1[i]= sum
//        sum += array1[i]
//    }
//    for (i in 0 until array1.size) {
//        print("${array1[i]} ")
//    }


//7    val input = Scanner(System. `in`)
//    val n = input.nextInt()
//    val array1 = IntArray(n)
//    for(i in 0 until n) {
//        array1[i] = input.nextInt()
//    }
//    for(i in n-1 downTo 0) {
//        print("${array1[i]} ")
//    }


//8    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val array1 = IntArray(n)
//    var count = 0
//    for(i in 0 until n) {
//        array1[i] = input.nextInt()
//    }
//    for(i in 0 until n) {
//        if(array1[i] % 2 == 1) {
//            count++
//            print("${array1[i]} ")
//        }
//    }
//    println("toqlar soni=$count")


//9    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val array1 = IntArray(n)
//    var count = 0
//    for (i in 0 until n) {
//        array1[i] = input.nextInt()
//    }
//    for (i in n - 1 downTo 0) {
//        if(array1[i] % 2 == 0) {
//            count++
//            print("${array1[i]} ")
//        }
//    }
//
//    println("juftlar soni=$count")


//10    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val array1 = IntArray(n)
//    for(i in 0 until n) {
//        array1[i] = input.nextInt()
//    }
//    for(i in 0 until n) {
//        if(array1[i] % 2 == 0) {
//            print("${array1[i]} ")
//        }
//    }
//    for(i in n - 1 downTo 0) {
//        if(array1[i] % 2 == 1) {
//            print("${array1[i]} ")
//        }
//    }


//11    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val array1 = IntArray(n)
//    for(i in 0 until n) {
//        array1[i] = input.nextInt()
//    }
//    //1 2 3 4 5 6 7  8 9 10   4 7 10
//    val k = input.nextInt()
//    for(i in k until n step 3) {
//        print("${array1[i]} ")
//    }


//12    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val array1 = IntArray(n)
//    for(i in 0 until n) {
//        array1[i] = input.nextInt()
//    }
//    for(i in 0 until n step 2) {
//        print("${array1[i] } ")
//    }


//13    val input = Scanner(System.`in`)
//    print("введите четное число!")
//    val n = input.nextInt()
//    val array1 = IntArray(n)
//    for(i in 0 until n) {
//        array1[i] = input.nextInt()
//    }
//    for(i in n -1  downTo 1 step 2) {
//        print("${array1[i]} ")
//    }


//14    val input = Scanner(System.`in`)
//    print("введите число")
//    val n = input.nextInt()
//    val array1 = IntArray(n)
//    for(i in 0 until n) {
//        array1[i] = input.nextInt()
//    }
//    for(i in 0 until n step 2) {
//        print("${array1[i]} ")
//    }
//    for(i in 1 until n step 2) {
//        print("${array1[i]} ")
//    }


//15    val input = Scanner(System.`in`)
//    print("введите нечетное число!")
//    val n = input.nextInt()
//    val array1 = IntArray(n)
//    for(i in 0 until n) {
//        array1[i] = input.nextInt()
//    }
//    for(i in 1 until n step 2) {
//        print("${array1[i]} ")
//    }
//    for(i in n-1 downTo 0 step 2) {
//        print("${array1[i]} ")
//    }


//16    val input = Scanner(System.`in`)
//    print("введите число")
//    val n = input.nextInt()
//    val array1 = IntArray(n)
//    var basi = 0
//    var aqiri = n - 1
//    for (i in 0 until n) {
//        array1[i] = input.nextInt()
//    }
//    while (basi < aqiri) {
//        if (basi + 1 < aqiri) {
//            print("${array1[basi]} ")
//        }
//        if (aqiri - 1 > basi) {
//            print("${array1[aqiri]} ")
//        }
//        basi++
//        aqiri--
//    }


//17    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val a = IntArray(n){input.nextInt()}
//    var basi  = 0
//    var aqiri = n - 1
//    while(basi < aqiri) {
//        if(basi + 1 <= aqiri) {
//            print("${a[basi]} ${a[basi + 1]} ")
//        }
//        if(aqiri - 1 > basi) {
//            print("${a[aqiri]} ${a[aqiri- 1]} ")
//        }
//        basi += 2
//        aqiri -= 2
//    }
//    if(basi == aqiri) {
//        print("${a[basi]}")
//    }


//18    val input = Scanner(System. `in`)
//    val n = input.nextInt()
//    val array = IntArray(n)
//    for(i in 0 until n) {
//        array[i] = input.nextInt()
//    }
//    val last = array[n - 1]
//    var result = 0
//    for(i in 0 until n - 1) {
//        if(array[i] < last){
//            result = array[i]
//            break
//        }
//    }
//    println(result)


//19    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val array = IntArray(n)
//    for(i in 0 until n) {
//        array[i] = input.nextInt()
//    }
//    var ind = 0
//    for(i in 1 until n - 1){
//        if(array[i] > array[0] && array[n - 1] > array[i]){
//            ind = i
//        }
//    }
//    println(ind)


//20    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val array = IntArray(n)
//    val K = input.nextInt()
//    val L = input.nextInt()
//    for(i in 0 until n) {
//        array[i] = input.nextInt()
//    }
//    var summa = 0
//    for(i in K ..L) {
//            summa += array[i]
//    }
//    println(summa)


//21    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val array = IntArray(n)
//    val K = input.nextInt()
//    val L = input.nextInt()
//    for(i in 0 until n) {
//        array[i] = input.nextInt()
//    }
//    var summa = 0.0
//    var count = 0
//    for(i in K ..L) {
//        summa += array[i]
//        count++
//    }
//    val c = summa/count
//    println(c)


//22    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val array = IntArray(n)
//    val K = input.nextInt()
//    val L = input.nextInt()
//    for(i in 0 until n) {
//        array[i] = input.nextInt()
//    }
//    var summa = 0
//    for(i in 0 until n) {
//        if(i < K || i > L) {
//            summa += array[i]
//        }
//    }
//    println(summa)


//23    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val array = IntArray(n)
//    for(i in 0 until n) {
//        array[i] = input.nextInt()
//    }
//    val K = input.nextInt()
//    val L = input.nextInt()
//    var summa = 0.0
//    var count = 0
//    for(i in 0 until n) {
//        if(i < K || i > L) {
//            summa += array[i]
//            count++
//        }
//    }
//    val c = summa/count
//    print(c)


//24    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val array = IntArray(n)
//    for(i in 0 until n) {
//        array[i] = input.nextInt()
//    }
//    var arifmetik = true
//    val d = array[1] - array[0]
//    for(i in 2 until n) {
//        if(array[i] - array[i - 1] != d) {
//            arifmetik = false
//        }
//    }
//    if(arifmetik) {
//        print(d)
//    } else {
//        print(0)
//    }


//25    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val array = IntArray(n)
//    for(i in 0 until n) {
//        array[i] = input.nextInt()
//    }
//    var arifmetik = true
//    val g = array[1] / array[0]
//    for(i in 2 until n) {
//        if(array[i] / array[i - 1] != g) {
//            arifmetik = false
//        }
//    }
//    if(arifmetik) {
//        print(g)
//    } else {
//        print(0)
//    }


//26    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val array = IntArray(n)
//    for(i in 0 until n) {
//        array[i] = input.nextInt()
//    }
//    for(i in 1 until n) {
//        if(array[i] % 2 == array[i - 1] % 2) {
//           println(i)
//            return
//        }
//    }
//    println(0)


//27    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val array = IntArray(n)
//    for(i in 0 until n) {
//        array[i] = input.nextInt()
//    }
//    for(i in 1 until n) {
//        if(array[i] > 0 == array[i - 1] > 0) {
//            println(i)
//            return
//        }
//    }
//    println(0)


//28    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val array = IntArray(n)
//    for(i in 0 until n) {
//        array[i] = input.nextInt()
//    }
//    var min = Int.MAX_VALUE
//    for(i in 0 until n) {
//        if (i % 2 == 0) {
//            if (array[i] < min) {
//                min = array[i]
//            }
//        }
//    }
//    println(min)


//29    val input = Scanner(System. `in`)
//    val n = input.nextInt()
//    val array = IntArray(n)
//    for(i in 0 until n ) {
//        array[i] = input.nextInt()
//    }
//    var max = Int.MIN_VALUE
//    for(i in 0 until n) {
//        if(i % 2 == 1) {
//            if(array[i] > max) {
//                max = array[i]
//            }
//        }
//    }
//    println(max)


//30    val input = Scanner(System. `in`)
//    val n = input.nextInt()
//    val array = IntArray(n)
//    for(i in 0 until n) {
//        array[i] = input.nextInt()
//    }
//    for(i in 0 until n -1) {
//        if(array[i] > array[i +1]) {
//            print("${array[i]} ")
//        }
//    }


//31    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val array = IntArray(n)
//    for(i in 0 until n) {
//        array[i] = input.nextInt()
//    }
//    for(i in n-1 downTo 1) {
//        if(array[i] > array[i - 1]) {
//            print("${array[i]} ")
//        }
//    }


//32   val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val array = IntArray(n)
//    for(i in 0 until n) {
//        array[i] = input.nextInt()
//    }
//    //local min
//
//    for(i in 1 until n -1) {
//        if(array[i] < array[i + 1] && array[i] < array[i - 1 ]) {
//            println("${array[i]}")
//            break
//        }
//    }


//33    val input = Scanner(System. `in`)
//    val n = input.nextInt()
//    val array = IntArray(n)
//    for(i in 0 until n) {
//        array[i] = input.nextInt()
//    }
//    for(i in 1 until n -1 ) {
//        if (array[i] > array[i + 1] && array[i] > array[i - 1]) {
//            println("${array[i]}")
//            break
//        }
//    }


//34    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val array = IntArray(n)
//    for(i in 0 until n) {
//        array[i] = input.nextInt()
//    }
//    var max = Int.MIN_VALUE
//    for(i in 1 until n - 1) {
//        if (array[i] < array[i + 1] && array[i] < array[i - 1] && array[i] > max) {
//            max = array[i]
//        }
//    }
//    println("$max ")


//35    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val array = IntArray(n)
//    for(i in 0 until n) {
//        array[i] = input.nextInt()
//    }
//    var min = Int.MAX_VALUE
//    for(i in 1 until n -1) {
//        if(array[i] > array[i + 1] && array[i] > array[i - 1] && array[i] < min) {
//            min = array[i]
//        }
//    }
//    println("$min")


//36    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val array = IntArray(n)
//    for (i in 0 until n) {
//        array[i] = input.nextInt()
//    }
//    var max = Int.MIN_VALUE
//    for (i in 1 until n - 1) {
//        val lmi = array[i] < array[i + 1] && array[i] < array[i - 1] //true false
//        val lma = array[i] > array[i + 1] && array[i] > array[i - 1] //true false
//
//        if(!(lmi || lma) && max < array[i]){
//            max = array[i]
//        }
//    }
//    //1 2 3 4 5 6 7 8 9 10
//    if(max < array[0]) max = array[0]
//
//    if(max < array[n - 1]) max = array[n - 1]
//
//    if(max == Int.MIN_VALUE) println(0)
//    else println(max)


//37    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val array = IntArray(n)
//    for(i in 0 until n) {
//        array[i] = input.nextInt()
//    }
//    var count = 0
//    var inc = 0
//    for(i in 0 until n-1) {
//        if(array[i] < array[i + 1]) {
//            inc++
//        }
//        else {
//            if(inc > 0) {
//                count++
//                inc = 0
//            }
//        }
//    }
//    if(inc > 0) {
//        count++
//    }
//    println("$count")


//38    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val array = IntArray(n)
//    for(i in 0 until n) {
//        array[i] = input.nextInt()
//    }
//    var count = 0
//    var inc = 0
//    for(i in 0 until n-1) {
//        if(array[i] > array[i + 1]) {
//            inc++
//        }
//        else {
//            if(inc > 0) {
//                count++
//                inc = 0
//            }
//        }
//    }
//    if(inc > 0) {
//        count++
//    }
//    println(count)


//39    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val array = IntArray(n)
//    for(i in 0 until n) {
//        array[i] = input.nextInt()
//    }
//    var count = 0
//    var inc = 0
//    var dec = 0
//1 2 2 3
//        if(array[i] > array[i + 1]) {
//            if(inc > 0) {
//                count++
//                inc = 0
//
//            }
//            dec++
//
//        } else if(array[i] < array[i + 1]){
//            if(dec > 0) {
//                count++
//                dec = 0
//            }
//            inc++
//        } else {
//            if(inc > 0 || dec > 0){
//                count++
//                inc = 0
//                dec = 0
//            }
//        }
//    }
//    if(inc > 0 || dec > 0) {
//        count++
//    }
//    println(count)


//40    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val array = IntArray(n)
//    for (i in 0 until n) {
//        array[i] = input.nextInt()
//    }
//    val R = input.nextInt()
//    var element = array[0]
//    var min = abs(R - element)
//
//    for (i in 1 until n) {
//        val x = abs(array[i] - R)
//        if(x < min){
//            min = x
//            element = array[i]
//        }
//    }
//    println("araliq: $min, element: $element")


//41    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val array = IntArray(n) { input.nextInt() }
//    var maxSum = array[0] + array[1]
//    var index = 0
//    for(i in 1 until n -1 ) {
//        val sum = array[i] + array[i+1]
//        if(sum > maxSum) {
//            maxSum = sum
//            index = i
//        }
//    }
//    println("$index ${index + 1}")


//42    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val array = IntArray(n) { input.nextInt() }
//    var R = input.nextInt()
//    var enJaqinSumma = abs(R - (array[0] + array[1]))
//    var e1 = array[0]
//    var e2 = array[1]
//    for (i in 1 until n - 1) {
//        val x = abs(R - array[i] - array[i + 1])
//        if (x < enJaqinSumma) {
//            enJaqinSumma = x
//            e1 = array[i]
//            e2 = array[i + 1]
//        }
//    }
//    println("$e1 $e2 $enJaqinSumma")


//43    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val array = IntArray(n)
//    for (i in 0 until n) {
//        array[i] = input.nextInt()
//    }
//    var count = 1
//    for(i in 1 until n) {
//        if(array[i] != array[i-1]) {
//            count++
//        }
//    }
//    println(count)


//44    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val array = IntArray(n)
//    for(i in 0 until n) {
//        array[i] = input.nextInt()
//    }
//    var i1 = 0
//    var i2 = 0
//    var found = false
//    for(i in 0 until n-1) {
//        for(j in i+1 until n) {
//            if(array[i] == array[j]) {
//                i1 = i
//                i2 = j
//                found = true
//                break
//            }
//        }
//        if(found) break
//    }
//    println(i1)
//    println(i2)


//45    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val array = IntArray(n)
//    for(i in 0 until n) {
//        array[i] = input.nextInt()
//    }
//    var i1 = 0
//    var i2 = 1
//    var result = abs(array[1] - array[0])
//    for(i in 2 until n) {
//        var modul = abs(array[i] - array[i-1])
//        if(result > modul) {
//            modul = result
//            i1 = i-1
//            i2 = i
//        }
//    }
//    println("$i1 $i2")


//46    val input =Scanner(System.`in`)
//    val n = input.nextInt()
//    val array = IntArray(n)
//    for(i in 0 until n) {
//        array[i] = input.nextInt()
//    }
//    val R = input.nextInt()
//    var min = Int.MAX_VALUE
//    var e1 = 0
//    var e2 = 0
//    for (i in 1 until n - 1) {
//        for(j in 0 until n) {
//            val x = abs(R - array[i] - array[i + 1])
//            if (x < min) {
//               min = x
//                e1 = array[i]
//                e2 = array[j]
//            }
//        }
//    }
//    println("$e1 $e2 ")


//47   val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val array = IntArray(n)
//    for (i in 0 until n) {
//        array[i] = input.nextInt()
//    }
//    for(i in 0 until n) {
//        var pavtor = false
//        for(j in 0 until i) {
//            if(array[j] == array[i]) {
//                pavtor = true
//            }
//        }
//        if(!pavtor) {
//            print("${array[i]} ")
//        }
//    }


//48    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val array = IntArray(n)
//    for (i in 0 until n) {
//        array[i] = input.nextInt()
//    }
//    var maxsani = 0
//    for(i in 0 until n) {
//        var c = 1
//        for(j in i+1 until n) {
//            if(array[j] == array[i]) c++
//        }
//        if(maxsani < c) {
//            maxsani = c
//        }
//    }
//    print(maxsani)


//49    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val array = IntArray(n)
//    for(i in 0 until n) {
//        array[i] = input.nextInt()
//    }
//    val used = IntArray(n + 1)
//    for(i in 0 until n )  {
//        val value = array[i]
//        if(value < 1 || value > n || used[value] == 1) {
//            print(i + 1)
//            return
//        }
//        used[value] = 1
//    }
//    println(0)


//50    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val array = IntArray(n)
//    for(i in 0 until n) {
//        array[i] = input.nextInt()
//    }
//    var count = 0
//    for(i in 0 until n-1) {
//       if(array[i] > array[i+1]) {
//           count++
//       }
//    }
//    println(count)


//    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val a = IntArray(n)
//    val b = IntArray(n)
//    for(i in 0 until n) {
//        a[i] = input.nextInt()
//    }
//    for(i in 0 until n) {
//        b[i] = input.nextInt()
//    }
//    for(i in 0 until n) {
//        val temp = a[i]
//        a[i] = b[i]
//        b[i] = temp
//    }
//    for(i in 0 until n) {
//        print("${a[i]} ")
//    }
//    println()
//    for(i in 0 until n) {
//        print("${b[i]} ")
//    }



//51   val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val a = IntArray(n) { input.nextInt() }
//    val b = IntArray(n) { input.nextInt() }
//    for(i in 0 until n) {
//        a[i] = b[i].also {b[i] = a[i] }
//    }
//    for(i in a) print("$i")
//    println()
//    for(i in b) print("$i")


//51    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val a = IntArray(n) { input.nextInt() }
//    val b = a.copyOf()
//    a[0] = 9
//    for(i in 0 until n) {
//        a[i] = b[i].also {b[i] = a[i] }
//    }
//    for(i in a) print("$i ")
//    println()
//    for(i in b) print("$i ")


//52    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val a = IntArray(n) { input.nextInt() }
//    val b = DoubleArray(n)
//    for(i in 0 until n) {
//        if(a[i] < 5) {
//            b[i] = 2.0 * a[i]
//        }
//        else {
//            b[i] = a[i] / 2.0
//        }
//    }
//    for(i in 0 until n) {
//        println("${b[i]} ")
//    }



//53    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val a = IntArray(n) { input.nextInt() }
//    val b = IntArray(n) { input.nextInt() }
//    var c = IntArray(n)
//    for(i in 0 until n) {
//        c[i] = if(a[i] > b[i] ) a[i]
//        else b[i]
//    }
//
//    for (i in 0 until n) {
//        print("${c[i]} ")
//    }


//54    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val a = IntArray(n)
//    var bsizee = 0
//    for(i in 0 until n) {
//        a[i] = input.nextInt()
//        if(a[i] % 2 == 0) {
//            bsizee++
//        }
//    }
//    val b = IntArray(bsizee)
//    var j = 0
//    for(i in 0 until n) {
//        if(a[i] % 2 == 0) {
//            b[j] = a[i]
//            j++
//        }
//    }
//    println(bsizee)
//    for(i in 0 until bsizee) {
//        println(b[i])
//    }


//55    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val a = IntArray(n)
//    for(i in 0 until n) {
//        a[i] = input.nextInt()
//    }
//    var count = 0
//
//    for(i in 1 until n step 2) {
//        count++
//    }
//    println(count)
//    for(i in 1 until n) {
//        if(i % 2 == 1) {
//            println(a[i])
//        }
//    }


//56    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val a = IntArray(n)
//    for(i in 0 until n ) {
//        a[i] = input.nextInt()
//    }
//    var count = 0
//    for(i in 3 until n step 3) {
//        count++
//    }
//    println(count)
//    for(i in 3 until n) {
//        if(i % 3 == 0) {
//            println(a[i])
//        }
//    }


//57    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val a = IntArray(n)
//    for(i in 0 until n) {
//        a[i] = input.nextInt()
//    }
//    for(i in 0 until n step 2) {
//        print("${a[i]} ")
//    }
//    for(i in 1 until n step 2) {
//        print("${a[i]} ")
//    }


//58    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val a = IntArray(n)
//    for(i in 0 until n) {
//        a[i] = input.nextInt()
//    }
//    val b = IntArray(n)
//    var sum = 0
//    for(i in 0 until n) {
//        sum += a[i]
//        b[i] = sum
//    }
//    println(b.joinToString())


//59    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val a = IntArray(n)
//    for(i in 0 until n) {
//        a[i] = input.nextInt()
//    }
//    val b = IntArray(n)
//    var sum = 0
//    var ans = 0
//    for(i in 0 until n) {
//        ans++
//        sum += a[i]
//        b[i] = sum / ans
//    }
//    println(b.joinToString())


//60    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val a = IntArray(n)
//    for(i in 0 until n) {
//        a[i] = input.nextInt()
//    }
//    val b = IntArray(n)
//    var sum = 0
//    for(i in n -1 downTo 0) {
//        sum += a[i]
//        b[i] = sum
//    }
//    println(b.joinToString())


//61    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val a = IntArray(n)
//    for(i in 0 until n) {
//        a[i] = input.nextInt()
//    }
//    val b = DoubleArray(n)
//    var sum = 0.0
//    for(i in n-1 downTo 0) {
//        sum += a[i]
//        b[i] = sum / (n-i)
//    }
//    println(b.joinToString())


//62    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val a = IntArray(n)
//    for(i in 0 until n) {
//        a[i] = input.nextInt()
//    }
//    val b = IntArray(n)
//    val c = IntArray(n)
//    var countB = 0
//    var countC = 0
//    for(i in 0 until n) {
//        if(a[i] > 0) {
//            b[countB] = a[i]
//            countB++
//        } else if(a[i] < 0) {
//            c[countC] = a[i]
//            countC++
//        }
//    }
//    println(countB)
//    for(i in 0 until countB) {
//        print("${b[i]} ")
//    }
//    println()
//    println(countC)
//    for(i in 0 until countC) {
//        print("${c[i]} ")
//    }


//63    val input = Scanner(System.`in`)
//    val n = 5
//    val a = IntArray(n) { input.nextInt() }
//    val b = IntArray(n) { input.nextInt() }
//    var c = IntArray(n * 2)
//    var i = 0
//    var j = 0
//    var k = 0
//    while(i < n && j < n) {
//        if(a[i] <= b[j]) {
//            c[k++] = a[i++]
//        } else {
//            c[k++] = b[j++]
//        }
//    }
//    while(i < n) {
//        c[k++] = a[i++]
//    }
//    while(j < n) {
//        c[k++] = b[j++]
//    }
//    print(c.joinToString())



//63    val input = Scanner(System.`in`)
//    val n = 5
//    val a = IntArray(n) { input.nextInt() }
//    val b = IntArray(n) { input.nextInt() }
//    var c = IntArray(n * 2)
//    for(i in 0 until n) {
//        c[i] = a[i]
//        c[n+ i] = b[i]
//    }
//    c.sort()
//    println(c.joinToString())


//64    val input = Scanner(System.`in`)
//    val n = 5
//    val a = IntArray(n) { input.nextInt() }
//    val b = IntArray(n) { input.nextInt() }
//    val c = IntArray(n) { input.nextInt() }
//    var d = IntArray(n * 3)
//    for(i in 0 until n) {
//        d[i] = a[i]
//        d[n+ i] = b[i]
//        d[2*n+i] = c[i]
//    }
//    d.sort()
//    println(d.joinToString())


//65    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val a = IntArray(n)  { input.nextInt() }
//    val k = input.nextInt()
//    for(i in a.indices) {
//        if(i == k) continue
//        a[i] += a[k]
//    }
//    a[k] += a[k]
//    println(a.joinToString())


//65    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val a = IntArray(n)  { input.nextInt() }
//    val k = input.nextInt()
//    val ak = a[k]
//    for(i in a.indices) {
//        a[i] += ak
//    }
//
//    println(a.joinToString())



//66    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val a = IntArray(n) { input.nextInt() }
//    var k = 0
//    for(i in a.indices) {
//        if(a[i] % 2 == 0) {
//            k = i
//            break
//        }
//    }
//    for(i in a.indices) {
//        if(a[i] % 2 == 0) {
//            if(i == k) continue
//            a[i] += a[k]
//        }
//    }
//    println(a.joinToString())


    // six seven
//    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val a = IntArray(n) {input.nextInt() }
//    var k = 0
//    for(i in a.indices) {
//        if(a[i] % 2 == 1) {
//            k = i
//        }
//    }
//    for(i in a.indices) {
//        if(a[i] %2 == 1) {
//            if(i == k) continue
//            a[i] += a[k]
//        }
//    }
//    println(a.joinToString())


//68    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val a = IntArray(n) {input.nextInt() }
//    var minInd = 0
//    var maxInd = 0
//    for(i in a.indices) {
//        if(a[minInd] > a[i]) minInd = i
//        if(a[maxInd] < a[i]) maxInd = i
//    }
//    val temp = a[minInd]
//    a[minInd] = a[maxInd]
//    a[maxInd] = temp
//    println(a.joinToString())




    //как ХАХАХААХХАХ










}

















