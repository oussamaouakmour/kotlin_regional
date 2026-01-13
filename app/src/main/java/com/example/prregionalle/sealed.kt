package com.example.prregionalle

import kotlin.math.PI

sealed class Form{
    data class cercle(val rayon : Double): Form(){
        fun aire(): Double{
            return rayon * rayon * PI
        }
    }
    data class rectangle(val longueur : Double , val largeur : Double): Form(){
        fun aire(): Double{
            return longueur *  largeur
        }
    }
    data class carre(val cote : Double): Form(){
        fun aire(): Double{
            return cote * cote
        }
    }
}
fun handle(form: Form){
   val cal = when(form){
       is Form.cercle -> println("  ${form.aire()}")
       is Form.rectangle -> println("  ${form.aire()}")
       is Form.carre -> println("  ${form.aire()}")
   }




}
/*fun main(){
    val c= Form.cercle(300.00)
    val r=Form.rectangle(700.00,5888.88)
    val ca= Form.carre(500.00)
handle(c)
    handle(r)
    handle(ca)
}*/