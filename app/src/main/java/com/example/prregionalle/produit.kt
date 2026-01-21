package com.example.prregionalle

class Produit(
    val nom :String,
    var prix: Double
    ){
    val listProduit: MutableList<Produit> = mutableListOf()

    fun addProduit(produit: Produit){
        listProduit.add(produit)
    }
    fun systeme(){
        for (elm in listProduit){
            if (elm.nom.contains('a') && elm.prix >= 100){
                println("Name Prudoit : ${elm.nom} prix: ${elm.prix}")
            }
        }

    }
}

/*fun main(){
    val bimo = Produit("abimo", 120.0)
    val bimo1 = Produit("a", 120.0)
    val bimo2 = Produit("cbimo", 120.0)
    bimo.addProduit(bimo)
    bimo.addProduit(bimo1)
    bimo.addProduit(bimo2)
    bimo.systeme()
}*/
