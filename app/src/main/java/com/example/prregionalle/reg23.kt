package com.example.prregionalle

/*/*Exercice 1 : (4pts)
Donnez l'équivalent de ce code java en koltin :
Public class Etablissement {
    private final String code; private final String nom; private final int capacité;
    public Etablissement (String code, String nom, int capacité)
    { this.code = code; this.nom = nom; this.capacité = capacité }
    public String getcode O { return code; } public String getnom { return nom; }
    public int getcapacitéO { return capacité; 3}*/ */
data class Etablissement(val code : String , val nom : String ,val capacite : Int)
/*On souhaite développer une application en Kotlin permettant d'informatiser la gestion des
 comptes des clients d'une banque :
1) Créer une classe Compte avec un constructeur qui prend en paramètre le code et le
 solde du compte. A sa création, un compte bancaire a un solde nul. (2pts)
a) Cette classe contient 2 méthodes :
* Déposer (somme : int) : qui permet de déposer une somme d'argent dans le compte. (2pts)
* Retirer (somme : int) : qui permet de retirer une somme d'argent du compte.
(2pts)
b) Redéfinir la méthode toStringO pour afficher les caractéristiques d'un compte. (2pts) */
open class Compte(val code : String , var solde : Int){
    open fun deposer(somme : Int){
        if (somme > 0){
            solde += somme
        }
    }
   open fun retirer(somme : Int ) {
        if (somme > 0 && somme <= solde){
            solde -= somme
        }else{
            println("le solde unsoufison")
        }
    }

    override fun toString(): String {
        return "$code $solde"
    }
}
/* 2) Créer la classe CompteEpargne : un compte épargne est un compte bancaire
 qui possède en plus un champ « Taux Intérêt-6 » et une méthode calculIntérêt qui
 permet de mettre à jour le solde en tenant compte des intérêts. (3pts)
a) Réécrire le constructeur de cette classe.(2pts)
b) Redéfinir la méthode Déposer (somme : int) pour la classe CompteEpargne.*/
class CompteEpargne(code : String ,  solde : Int, var tauxInteret : Int = 6): Compte(code , solde)
{
    fun calculIntérêt(){

        solde += solde * tauxInteret / 100


    }
    override fun deposer(somme: Int) {
        super.deposer(somme)
        println("la somme ")
    }



}
/*3) Créer la classe ComptePayant : Un compte payant est un compte
 bancaire pour lequel chaque opération de retrait et de versement est
 payante et vaut 5 DH.
(3pts)
a) Réécrire le constructeur de cette classe. (2pts)
b) Redéfinir les méthodes Déposer (somme : int) et Retirer (somme : int)
 pour la classe ComptePayant. (2pts)™
4) Classe Test : tester les trois classes déjà crées dans un programme principal :
a) Créer deux objets compteCourant. (1pts)
b) Effectuer un dépôt dans le solde du premier compte. (1pts)
 c) Créer un objet comptePayant. (1pts)
d) Effectuer un dépôt et un retrait dans le compteEpargne crée. (1pts)
e) Ajouter une fonction d'extension de la classe compteEpargne qui permet
d'afficher le solde du compte. (2pts)
f) Utiliser cette fonction pour afficher les soldes des deux comptes
épargne crées. (1pts)
 */
class ComptePayant(code : String ,  solde : Int): Compte(code , solde)
{
    override fun deposer(somme: Int) {
       if (somme >= 5){
        super.deposer(somme - 5)
    }else{
        println("le solde est sufesom")
       }
    }
    override fun retirer(somme: Int){
        if (somme >= 5 ){
            solde -= 5
            super.retirer(somme)
    }else
    println("le solde est sufesom")
    }


}
/*fun main(){
    val c1= Compte("hj678",5000)
    val c2 = Compte("798jh",8000)
c1.deposer(100)
    val cp1 = ComptePayant("3848jhfj",59999)
    cp1.retirer(7677)
    cp1.deposer(788888)
    fun CompteEpargne.afficher(){
        println("la solde ${this.solde} le code $code est tva $tauxInteret")
    }
    val cp2 = ComptePayant("3848jhfj",5999988)
    cp2.retirer(76)
    cp2.deposer(78888888)

}*/
enum class TypeUtilisateur {
    ETUDIANT, PROFESSEUR
}

class UtilisateurInvalideException(message: String) : Exception(message)
class Utilisateur(
    val id: Int,
    val nom: String,
    val type: TypeUtilisateur
) {
    init {
        if (id <= 0) {
            throw UtilisateurInvalideException("ID invalide")
        }
        if (nom.isBlank()) {
            throw UtilisateurInvalideException("Nom vide")
        }
    }
}
class GestionUtilisateurs {

    private val utilisateurs = mutableListOf<Utilisateur>()

    fun ajouterUtilisateur(u: Utilisateur) {
        utilisateurs.add(u)
    }

    fun rechercherParId(id: Int): Utilisateur? {
        return utilisateurs.find { it.id == id }
    }

    fun filtrerParType(type: TypeUtilisateur): List<Utilisateur> {
        return utilisateurs.filter { it.type == type }
    }

    fun supprimer(id: Int): Boolean {
        val u = rechercherParId(id)
        return utilisateurs.remove(u)
    }
}

/* Questions (pour écrire la fonction main())

❓1. Créez trois livres avec des statuts différents (DISPONIBLE, EMPRUNTE, RESERVE).

❓2. Ajoutez ces livres à l’objet GestionBibliotheque1.

❓3. Recherchez un livre à l’aide de son ISBN et affichez le résultat.

❓4. Modifiez le statut d’un livre pour le passer à EMPRUNTE.

❓5. Affichez la liste de tous les livres disponibles (DISPONIBLE).

❓6. Supprimez un livre en utilisant son ISBN.

❓7. Testez la gestion des exceptions en essayant de créer un livre avec un nombre de pages négatif (nombrePages = -5*/
fun main(){
    val l1 = Utilisateur(6,"oussama",TypeUtilisateur.ETUDIANT)
    val l2 = Utilisateur(90,"ali",TypeUtilisateur.PROFESSEUR)
    val g = GestionUtilisateurs()
    g.ajouterUtilisateur(l1)
    g.ajouterUtilisateur(l2)

    g.rechercherParId(l1.id)
    g.rechercherParId(l2.id)

}