package tp11

fun main(){
    val liste = listOf<Int>(10,20,30,40,50,60)

    val somme = fun(list: List<Int>) : Int {
        var total = 0
        for (i in list){
            total += i
        }
        return total
    }


    val resultat = somme(liste)
    println("La somme des nombres de la liste est : $resultat")
}

