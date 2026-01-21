package com.example.prregionalle

/*data class livre(val titre : String , val auteur : String , val anneePublication: Int)

 class  Bibliotheque{
     val listLivre: MutableList<livre> = mutableListOf()

     fun ajouterLivre(Livre : livre){
         listLivre.add(Livre)
     }
     fun retirerLivre(titre: String){
for (elm in listLivre){
   if (titre == elm.titre){
       listLivre.remove(elm)
   }

}


     }
fun chercherLivre(titre: String){

    for (n in listLivre){
if (titre == n.titre){
    println(n)
}

    }


}

fun afficherLivres(){
    println(listLivre)
}



 }*/


/*data class smartphon(val id:Int , val adress: String,val model: String, val prix: Double,val quantite : Int)
data class magasin(val nom: String,val adress: String){
    val list: ArrayList<smartphon> = arrayListOf()

    fun ajouter(Smartphon1:smartphon ) {
        list.add(Smartphon1)
    }
    fun recherch(idRecherche: Int) {
        for (elm in list) {
            if (idRecherche == elm.id) {
                println(elm)
            }
        }
    }
fun suppremet(idsupp : Int){
    for (elm in list){
        if(idsupp == elm.id){
            list.remove(elm)
        }
    }
}
    fun afficher(){
        println("le nom est $nom")
        println("le adress est $adress")
    }
}
fun main(){
    val m1 = magasin("phone","mars123")
    val s1=smartphon(1,"ert3","samsonga11",1234.567,3456)
    val s2=smartphon(2,"ert3","samsonga13",1234.567456,3456)
m1.ajouter(s1)
    m1.afficher()

} */
class animal(val nom : String ,val type : String )
class Zoo{
    private  val listzoo : MutableList<animal> = mutableListOf()
  fun ajouterAnimal(Animal: animal){
      listzoo.add(Animal)

  }
    fun  retirerAnimal(nom: String){
        for (n in listzoo){
            if (nom == n.nom){
                listzoo.remove(n)
            }
        }


    }
    fun afficher(){
        for (animal in listzoo){
            println("${animal.nom},${animal.type}")
        }

    }
}
/*fun main(){

        val zoo = Zoo()

        zoo.ajouterAnimal(animal("Lion", "Mammifère"))
        zoo.ajouterAnimal(animal("Serpent", "Reptile"))

        zoo.afficher()

        zoo.retirerAnimal("Lion")

        zoo.afficher()
    }*/


