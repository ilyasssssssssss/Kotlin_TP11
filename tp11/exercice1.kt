package tp11

fun calculate(x : Int, y : Int, operation:(Int, Int)-> Int): Int{
    return operation(x, y)
}

fun main(){
    val addition = {x : Int, y : Int -> x + y}

    val soustraction = {x : Int, y: Int -> x -y}

    val multiplication = { x: Int, y: Int -> x * y}

    println(calculate(3,6,addition))
    println(calculate(15,5,soustraction))
    println(calculate(5,10,multiplication))

}