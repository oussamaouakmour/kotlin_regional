package com.example.prregionalle

/*package com.example.prregionalle

import androidx.compose.ui.text.toLowerCase
import androidx.compose.ui.unit.IntOffset
import kotlin.math.min

/*
🔹 Fonctions normales (6 exercices)

1️⃣ Addition
Écrivez une fonction qui prend deux nombres et retourne leur somme.*/

fun addition(a : Int , b : Int): Int{
    return a + b


}

/*
2️⃣ Pair ou impair
Écrivez une fonction qui prend un nombre et retourne true si le nombre est pair, sinon false.
*/
fun Pairouimpair(n : Int): Boolean{

    if(n % 2 == 0){
        return true
    }
    else{
        return false
    }
}

/*
3️⃣ Maximum d’une liste
Écrivez une fonction qui prend une liste d’entiers et retourne le plus grand élément.
*/
fun Maximum(list: List<Int>): Int {
    var max = list[0]          // نخدو أول عنصر كبداية
    for (n in list) {           // ندوزو على جميع العناصر
        if (n > max) {
            max = n             // إلا لقينا عدد أكبر، نبدلو max
        }
    }
    return max
}







/*
4️⃣ Texte en majuscules
Écrivez une fonction qui prend une chaîne de caractères et retourne la même chaîne en majuscules.
*/
fun majuscules(nom : String): String{

    return nom.uppercase()

}


/*
5️⃣ Moyenne d’une liste
Écrivez une fonction qui prend une liste de nombres et retourne la moyenne.
*/
fun Moyenne(list: List<Double>): Double{
    var somme = 0.0
    var l = list[0]
    for(elm in list){
       somme += elm
    }
    val moyenne = somme / list.size
return moyenne
}



/*
6️⃣ Palindrome
Écrivez une fonction qui prend une chaîne de caractères et retourne true si c’est un palindrome, sinon false.

🔹 Fonctions Lambda (4 exercices)

7️⃣ Addition lambda
Créez une lambda qui prend deux nombres et retourne leur somme.*/
val  lambda = {a : Int , b : Int -> a + b}
/*
8️⃣ Vérification pair lambda
Créez une lambda qui prend un nombre et retourne true si c’est pair.
*/
val Vérification : (Int) -> Boolean = {l ->

    if (l % 2 == 0) true else   false


}





/*
9️⃣ Afficher chaque élément d’une liste
Créez une lambda qui prend une liste de chaînes et affiche chaque élément.
*/
val aficher : (List<String>) -> Unit = {liste ->
    liste.forEach { element ->
        print(element)
    }
}
/*
🔟 Somme d’une liste
Créez une lambda qui prend une liste d’entiers et retourne leur somme.*/

val sommmme : (List<Int>) -> Int = {
    listee ->
    var somme = 0
    for (m in listee){
        somme += m
    }

somme
}

fun main(){
   //1
    println(addition(2,5))
    //2
    println(Pairouimpair(4))
    //3
 val list = mutableListOf<Int>(1,4,7,90,87,67,50000)
println(Maximum(list))
    //4
    println(majuscules("hibasalih"))
    //5
  val listw = mutableListOf<Double>(200.88,300.00,600.67,77.00)
    println(Moyenne(listw))
    //7
    println(lambda(23,55))
    //8
    println(Vérification(7))
    //9
    val lt = mutableListOf<String>("hadik","wara","ali")
    println(aficher(lt))
    //10
    val mm = mutableListOf<Int>(22,33,9,7)
    println(sommmme(mm))
}*/