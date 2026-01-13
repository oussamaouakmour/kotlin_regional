package com.example.prregionalle

import androidx.compose.ui.input.nestedscroll.nestedScrollModifierNode
import kotlin.math.atan

/*🧪 Exercices : Listes et Boucles
🔹 Exercice 1 : Liste de nombres

Créez une liste de nombres entiers de 10 éléments (1 à 10).

Utilisez une boucle for pour afficher chaque élément.

Utilisez une **boucle for avec indices** pour afficher : "Élément à l'indice [i] = [valeur]"`

Calculez la somme de tous les nombres dans la liste et affichez-la.

Affichez uniquement les nombres pairs.*/
/*fun main(){

    val list = arrayListOf<Int>(1,2,3,4,5,6,7,8,9,10)
   var somme = 1
    for (elm in list){
        println(elm)
        somme = somme + elm

    }
println("la somme est $somme")


    for(i in list.indices) {
        println(" lindisse est $i = ${list[i]}")


    }


    for (elmm in list){
        if(elmm % 2 == 0){
            println("le nombres est paire $elmm")

        }else{
            println("le nombres est impaire $elmm")
        }


    }
*/







/* 🔹 Exercice 2 : Liste de chaînes


Créez une liste de noms : "Ali", "Sara", "Omar", "Yassine".

Utilisez une boucle for pour afficher chaque nom en majuscule.

Comptez et affichez combien de noms ont plus de 4 lettres.

Ajoutez un nouveau nom "Lina" à la liste et affichez la liste complète.

Supprimez le nom "Omar" et affichez la liste finale.*/

    /*val listt = mutableListOf<String>("Ali", "Sara", "Omar", "Yassine")
    var com = 0
    for (nom in listt){
        println(nom.uppercase())
    }
for (nm in listt){
    if (nm.length > 4){
      com ++
    }
}
    println("Nombre de noms avec plus de 4 lettres : $com")
    listt.add("Lina")
    println(listt)
    list.remove(list[2])
    println(listt)

*/

/*🔹 Exercice 3 : Liste d’objets

Créez une data class Employe avec :

nom: String

salaire: Double

Créez une liste d’employés :

"Ali", 3000.0

"Sara", 4500.0

"Omar", 2800.0

Affichez le nom et salaire de chaque employé.

Calculez le salaire moyen et affichez-le.

Affichez uniquement les employés dont le salaire est supérieur à 3000. */
    /* "Ali", 3000.0

        "Sara", 4500.0

        "Omar", 2800.0*/





      /*  val employes = hashMapOf<String, Double>()
        employes["Ali"] = 3000.0
        employes["Sara"] = 4500.0
        employes["Omar"] = 2800.0


        for (emp in employes) {
            println("Nom: ${emp.key}, Salaire: ${emp.value}")
        }


        var sommee = 0.0
        for (emp in employes) {
            sommee += emp.value
        }
        val moyenne = sommee / employes.size
        println("Salaire moyen : $moyenne")


        println("Employés avec salaire > 3000 :")
        for (emp in employes) {
            if (emp.value > 3000) {
                println(emp.value)
            }
        }
    }*/
