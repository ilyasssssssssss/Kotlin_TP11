package tp11


fun main(){
    val parite = fun(a : Int): Boolean{
        return a % 2 == 0
    }

    val numbers = listOf<Int>(10,5,22,16,19)

    for (i in numbers){
        if (parite(i)){
            println("Le nombre $i est pair")
        }else{
            println("Le nombre $i est impair")
        }
    }
}