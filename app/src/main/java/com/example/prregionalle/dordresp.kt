package com.example.prregionalle

/*Exercice Simple

Énoncé :
Créer une fonction applyToEach qui prend une liste d’entiers et une fonction,
et applique cette fonction à chaque élément de la liste. */
fun applyToEach(list: List<Int>, applique : (Int) -> Unit){
    for (elm in list){
        applique(elm)
    }

}
/*2️⃣ Exercice Moyen

Énoncé :
Créer une fonction filterCustom qui prend une liste d’entiers et une fonction condition (Int)
 -> Boolean, et retourne une nouvelle
liste avec seulement les éléments qui satisfont la condition. */
fun filterCustom(list: List<Int>, condition: (Int) -> Boolean): List<Int> {
    val result = mutableListOf<Int>() // liste vide li ghadi n3mrouha
    for (element in list) {
        if (condition(element)) { // ila l-element kaymchi m3a la condition
            result.add(element)   // zid l-element f la liste result
        }
    }
    return result // raja3 liste li t9blat condition
}

/*3️⃣ Exercice Avancé

Énoncé :
Créer une fonction compose qui prend deux fonctions (Int) -> Int et
retourne une nouvelle fonction (Int) -> Int qui applique
la première fonction au résultat de la deuxième. */
/*fun main(){
    val lisnnn = mutableListOf<Int>(1,2,3,4)

    applyToEach(lisnnn){
        println(it * 2)


        val nombres = listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)

        val pairs = filterCustom(nombres) { it % 2 == 0 } // ghir nombres pairs
        println(pairs) // [2, 4, 6, 8, 10]

        val grands = filterCustom(nombres) { it > 5 } // ghir nombres > 5
        println(grands) // [6, 7, 8, 9, 10]
    }

}*/