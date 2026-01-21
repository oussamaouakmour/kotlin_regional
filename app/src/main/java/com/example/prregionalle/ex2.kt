package com.example.prregionalle

enum class StatutLivre{
    DISPONIBLE,EMPRUNTE,RESERVE,EN_REPARATION
}
class LivreInvalideException(message : String): Exception(message)
class Livre(val isbn : Int , val nombrePages : Int ,var statut : StatutLivre ) {
    init {
        if (nombrePages <= 0) {
            throw LivreInvalideException("li nombra est inferieur a 0")
        }
        if (nombrePages > 10000) {
            throw LivreInvalideException(" nombre de pages est supérieur à 10 000. ")
        }
        if (isbn <= 0) {
            throw LivreInvalideException(" l'ISBN est inférieur ou égal à 0. ")
        }

    }
}
    class  GestionBibliotheque1(){

    val listbt : ArrayList<Livre> = arrayListOf()

    fun  ajouterLivre(livre: Livre): Unit{

        listbt.add(livre)
    }

    fun  trouverlivre(isbn: Int): Livre?{
         var tl = listbt.find { it.isbn == isbn }?:return null
         return tl

    }
fun filtrerParStatut(statut: StatutLivre): List<Livre>{
    val tll = listbt.filter { it.statut == statut }
    return tll
}
    /*fun supprimer(isbn: Int): Boolean{
        for (sp in listbt){
            if (isbn == sp.isbn){
                listbt.remove(sp)
                break
            }

        }
        return true
    }*/
        fun  supprimer(isbn: Int): Boolean{

            val r = listbt.find { it.isbn == isbn }
            listbt.remove(r)
            return true

        }
          fun modifierStatutLivre(isbn: Int, nouvStatut: StatutLivre){
              listbt.find { it.isbn == isbn }?.statut = nouvStatut

          }
       fun filtrerLivresSpecifiques(nbPagesMin: Int, listeIsbnValides:
        List<Int>): List<Livre>{
           val nmb = listbt.filter {nbPagesMin == it.nombrePages && it.isbn in listeIsbnValides}
           return nmb
       }

       fun  rechercheAvancee(minPages: Int, maxPages: Int): List<Livre>{
           val jk = listbt.filter {( it.nombrePages > minPages && it.nombrePages < maxPages ) || it.statut == StatutLivre.DISPONIBLE}
           return jk
       }
    }

/*fun main(){

        val l1 = Livre(77,78, StatutLivre.EN_REPARATION)

        val l2 = Livre(67,139,StatutLivre.EMPRUNTE)
        println(l2)
        val g1 = GestionBibliotheque1()

        g1.ajouterLivre(l1)
        g1.ajouterLivre(l2)


}*/