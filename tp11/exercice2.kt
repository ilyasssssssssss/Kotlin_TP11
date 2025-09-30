package tp11

fun main(){

    val number = listOf<Int>(1,2,3,4,12)
    val pairs = number.filter { it % 2 == 0 }
    val impairs = number.filter { it % 2 != 0 }
    val superieur = number.filter { it > 10 }

    println("Les nombres pairs : $pairs")
    println("Les nombres impaires : $impairs")
    println("Les nombres superieur de 10 : $superieur")

}