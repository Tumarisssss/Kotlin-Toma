import kotlin.math.abs
import kotlin.math.sqrt

fun main() {
//1        val day = when(readln().toInt()){
//            1 -> "Monday"
//            2 -> "Thuesday"
//            3 -> "Wednesday"
//            4 -> "Thursday"
//            5 -> "Friday"
//            6 -> "Saturday"
//            7 -> "Sunday"
//            else -> "Enter another day"
//        } //if
//    println(day)


// 2   val baho = when(readln().toInt()){
//        1 -> "jaman"
//        2 -> "qanaatlandirarsiz"
//        3 -> "qanaatlandirarli"
//        4 -> "норм"
//        5 -> "отлично"
//        else -> "введите другую оценку"
//
//    }
//    println(baho )


//3    val season = when(readln().toInt()){
//        1, 2, 12 -> "winter"
//        3,4,5 -> "spring"
//        6,7,8 -> "summer"
//        9, 10, 11 -> "autumn"
//
//
//        else -> "Enter another month"
//    } //if
//
//    println(season)


//4    val day = when(readln().toInt()) {
//        1 ,3, 5 , 7, 8, 10 , 12 -> "31 days"
//            4 , 6, 9, 11 -> "30 days"
//            2 -> "28 or 29 days"
//        else -> "enter another month"
//    }
//    println(day)


//5    val a = readln().toInt()
//    val b = readln().toInt()
//    val bich = when(readln().toInt()) {
//        1 -> a+b
//        2 -> a-b
//        3 -> a/b
//        4 -> a*b
//        else -> "enter another number"
//
//    }
//    println(bich )


//6    val input = readln().toDouble()
//    val command = readln().toInt()
//    val answer = when (command) {
//        1 -> input / 10
//        2 -> input * 1000
//        3 -> input
//        4 -> input / 1000
//        5 -> input / 100
//        else -> 0.0
//    }
//    if(answer != 0.0){
//        println("$answer metr")
//    } else {
//        println("enter another command")
//    }


//7    val input = readln().toDouble()
//        val command = readln().toInt()
//        val answer = when(command) {
//            1 -> input
//            2 -> input / 10000
//            3 -> input / 1000
//            4 -> input * 1000
//            5 -> input * 100
//            else -> 0.0
//        }
//    if(answer != 0.0) {
//        println("$answer kg")
//    }else {
//        println("enter another command")
//    }


// 8   val month = readln().toInt()
//    val day = readln().toInt()
//    val date = when (month) {
//        1,3,5,7,8,10,12 -> if(day in 1..31 ) day else 0
//        4,6,9,11 -> if(day in 1..30) day else 0
//        2 -> if(day in 1..28) day else 0
//        else -> 0
//    }
//    if(date == 0) {
//        println("chortsan ba baskasin kirgizsa")
//
//    } else {
//        val ans = when(month) {
//            1 -> "January"
//            2 -> "Fevral"
//            3 -> "Mart"
//            4 -> "Aprel"
//            5 -> "May"
//            6 -> "June"
//            7 -> "July"
//            8 -> "August"
//            9 -> "September"
//            10 -> "October"
//            11 -> "November"
//            else -> "December"
//        }
//        println("$date - $ans")
//    }
//
//        println("$date - $ans")
//    }


//10    val y = readln() //S south
//    val command = readln().toInt()
//
//    val result = when(y){
//        "S" -> {
//            when(command) {
//                0 -> "S"
//                1 -> "E"
//                2 -> "W"
//                else -> " "
//            }
//        }
//        "N" -> {
//            when(command)  {
//                0 -> "N"
//                1 -> "W"
//                2 -> "E"
//                else -> " "
//            }
//        }
//        "E" -> {
//            when(command)  {
//                0 -> "E"
//                1 -> "N"
//                2 -> "S"
//                else -> " "
//            }
//        }
//        "W" -> {
//            when(command)  {
//                0 -> "W"
//                1 -> "S"
//                2 -> "N"
//                else -> " "
//            }
//        }
//        else -> " "
//
//    }
//    if(result == " ") println("Enter correct command")
//    else println(result)


//11    val y = readln() //S south
//    val command1 = readln().toInt()
//    val command2 = readln().toInt()
//
//    val result = when(y){
//        "S" -> {
//            when(command1) {
//                0 -> "W"
//                1 -> "E"
//                2 -> "N"
//                else -> " "
//            }
//        }
//        "N" -> {
//            when(command1)  {
//                0 -> "E"
//                1 -> "W"
//                2 -> "S"
//                else -> " "
//            }
//        }
//        "E" -> {
//            when(command1)  {
//                0 -> "S"
//                1 -> "N"
//                2 -> "W"
//                else -> " "
//            }
//        }
//        "W" -> {
//            when(command1)  {
//                0 -> "N"
//                1 -> "S"
//                2 -> "E"
//                else -> " "
//            }
//        }
//        else -> " "
//    }
//    if(result == " ") println("Enter correct command")
//    val finally = when(result) {
//        "S" -> {
//            when(command2) {
//                0 -> "W"
//                1 -> "E"
//                2 -> "N"
//                else -> " "
//            }
//        }
//        "N" -> {
//            when(command2)  {
//                0 -> "E"
//                1 -> "W"
//                2 -> "S"
//                else -> " "
//            }
//        }
//        "E" -> {
//            when(command2)  {
//                0 -> "S"
//                1 -> "N"
//                2 -> "W"
//                else -> " "
//            }
//        }
//        "W" -> {
//            when(command2)  {
//                0 -> "N"
//                1 -> "S"
//                2 -> "E"
//                else -> " "
//            }
//        }
//        else -> " "
//    }
//    if(finally == " ") println("Enter correct command")
//    else println(finally)


//    12
//   val input = readln().toDouble()
//    val command = readln().toInt()
//    val pi = 3.14
//
//    val r = when(command) {
//        1 -> input
//        2 -> input/2
//        3 -> input/(2*pi)
//        4 -> sqrt( input/pi)
//        else -> 0.0
//    }
//
//    if(r != 0.0) {
//        val D = 2 * r
//        val L = 2 * pi * r
//        val S = pi * r * r
//        val result = when(command) {
//            1 -> "d=$D, l =$L, s=$S"
//            2 -> "r=$r, l =$L, s=$S"
//            3 -> "d=$D, r =$r, s=$S"
//            else -> "d=$D, l =$L, r=$r"
//        }
//        println(result)
//    } else {
//        println("enter command 1 to 4")
//    }
//
//}


//13    val input = readln().toDouble()
//    val command = readln().toInt()
//    val koren2 = sqrt(2.0)
//    val a = when(command) {
//        1 -> input
//        2 ->  input / koren2
//        3 -> koren2 * input
//        4 -> sqrt(input/2)
//        else -> 0.0
//    }
//    if(a != 0.0) {
//        val G = koren2 * 2
//        val H = a/ koren2
//        val S = a*a/2
//        val result = when(command) {
//            1 -> "gipotenuza=$G, Uzinligi=$H, Maydan=$S"
//            2 -> "katet=$a, Uzinligi=$H, Maydan=$S"
//            3 -> "gipotenuza=$G, katet=$a, Maydan=$S"
//            else -> "gipotenuza=$G, Uzinligi=$H, katet=$a"
//
//        }
//        println(result)
//    }else{
//        println("enter number 1 to 4")
//    }


//14    val input = readln().toDouble()
//    val command = readln().toInt()
//    val koren3 = sqrt(3.0)
//    val a = when (command) {
//        1 -> input
//        2 -> input * 6 / koren3
//        3 -> input * koren3
//        4 -> 2 * sqrt(input / koren3 )
//        else -> 0.0
//    }
//    if (a != 0.0) {
//        val R = a * (koren3 / 6)
//        val R2 = 2 * R
//        val S = a * a * (koren3 / 4)
//        val result = when (command) {
//            1 -> "радиус внутреного круга:$R,радиус внешнего угла:$R2,площадь:$S"
//            2 -> "сторана:$a,радиус внешнего угла:$R2,площадь:$S"
//            3 -> "радиус внутреного круга:$R,сторана:$a,площадь:$S"
//            else -> "радиус внутреного круга:$R,радиус внешнего угла:$R2,сторона:$a"
//        }
//        println(result)
//    } else {
//        println("enter number 1 to 4")
//    }


//15    val N = readln().toInt()
//    val M = readln().toInt()
//    var name = when(N){
//        6 -> "alti"
//        7 -> "jeti"
//        8 -> "segiz"
//        9 -> "togiz"
//        10 -> "on"
//        11 -> "valet"
//        12 -> "dama"
//        13 -> "karol"
//        14 -> "tuz"
//        else -> "enter number 6 to 14"
//    }
//    val surname = when(M){
//        1 -> "qiyiq"
//        2 -> "tu'ye"
//        3 -> "g'arg'a"
//        4 -> "krest"
//        else -> "enter number 1 to 4"
//    }
//    println("$name $surname")


//16    val n = readln().toInt()
//    if(n in 20..69) {
//        var onlik = n/10
//        var birlik = n%10
//        var result = when(onlik) {
//            2 -> "jigirma"
//            3 -> "otiz"
//            4 -> "qiriq"
//            5 -> "eliw"
//            6 -> "alpis"
//            else -> "baska san kirgizin"
//
//        }
//        result += when(birlik) {
//            1 -> " bir"
//            2 -> " eki"
//            3 -> " ush"
//            4 -> " tort"
//            5 -> " bes"
//            6 -> " alti"
//            7 -> " jeti"
//            8 -> " segiz"
//            9 -> " togiz"
//            else -> " "
//        }
//        println(result)
//    }


//    val n = readln().toInt()
//    if(n in 10..40) {
//        var onlik = n/10
//        var birlik = n% 10
//        var result = when(onlik){
//            1 ->"o`n"
//            2 -> "jigirma"
//            3 -> "otiz"
//            else -> "qiriq"
//        }
//        result += when(birlik) {
//            1 -> " bir"
//            2 -> " eki"
//            3 -> " ush"
//            4 -> " tort"
//            5 -> " bes"
//            6 -> " alti"
//            7 -> " jeti"
//            8 -> " segiz"
//            9 -> " togiz"
//            else -> " "
//        }
//        var finish = if (birlik ==0)
//            "misal"
//        else {
//            "ta misal"
//        }
//        println("$result $finish")
//    }


    val n = readln().toInt()
    if (n in 100..999) {
        var onlik = n / 10 % 10
        var birlik = n % 10
        var juzlik = n / 100

        var result = when (juzlik) {
            1 -> "bir"
            2 -> "eki"
            3 -> "ushjuz"
            4 -> "tortjuz"
            5 -> "besjuz"
            6 -> "altuiz"
            7 -> "jetuiz "
            8 -> "seguiz "
            else  -> "togiz"
        }

        result += " juz"

        result += when (onlik) {
            1 -> " on"
            2 -> " jigirma"
            3 -> " otiz"
            4 -> " qiriq"
            5 -> " eliw"
            6 -> " alpis"
            7 -> " jetpis"
            8 -> " segsen"
            9 -> " toqsan"
            else -> ""
        }

        result += when (birlik) {
            1 -> " bir"
            2 -> " eki"
            3 -> " ush"
            4 -> " tort"
            5 -> " bes"
            6 -> " alti"
            7 -> " jeti"
            8 -> " segiz"
            9 -> " togiz"

            else -> ""
        }


        println(result)
    }


}

