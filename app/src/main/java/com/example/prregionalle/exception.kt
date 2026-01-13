package com.example.prregionalle


//gestion de exception
/*package com.example.prregionalle


class SalaireInvalideException(message : String): Exception(message)
class AncienneteInvalideException(message: String): Exception(message)
/*Énoncé :

1️⃣ Créer une classe Employé caractérisée par :

nom : String

salaire : Double

anciennete : Int
*/
class Khedam(val nom : String , val salaire : Double , val anciennete:Int){

    init {
        if (salaire <= 0){
            throw SalaireInvalideException("Le salaire doit être supérieur à 0")
        }
        if (anciennete < 0 || anciennete > 40){
            throw AncienneteInvalideException("L'ancienneté doit être entre 0 et 40")
        }
    }
    override fun toString(): String {
        return "$nom $salaire $anciennete"
    }

}
fun main(){
    try {
        val ee = Khedam("oussama",2000.00,15)
        println(ee)
    }catch (ee: Exception){
        println(ee.message)
    }







}




/*
2️⃣

Le salaire doit être strictement positif, sinon lever l’exception
SalaireInvalideException avec le message :
"Le salaire doit être supérieur à 0"

L’ancienneté doit être entre 0 et 40, sinon lever l’exception
AncienneteInvalideException avec le message :

"L'ancienneté doit être entre 0 et 40"

3️⃣ Définir :

Les classes d’exceptions personnalisées

Les constructeurs de la classe Employé

La méthode toString()

4️⃣ 4️⃣ Dans fun main :

        Créer au moins un objet valide

Tester les exceptions avec des valeurs invalides

Gérer les exceptions avec try / catch*/*/