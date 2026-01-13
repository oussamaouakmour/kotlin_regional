package com.example.prregionalle

open class Personne(val nom : String , val age : Int){

  open  fun sePresenter(){
        print("le nom est $nom l'age est $age")
    }


}
open class employe(val salaire : Double , nom: String , age: Int): Personne(nom , age){

    fun travailler(){
        print("indiquant que l’employé travaille")
    }

    override fun sePresenter() {
        println("le nom est $nom l'age est $age sl $salaire" )


    }

}
class Manager(val departement : String , salaire: Double , nom: String , age: Int): employe(salaire,nom,age){
    fun gererEquipe(){
        println("indiquant que le manager gère une équipe")
    }

    override fun sePresenter() {
        println("le nom est $nom l'age est $age sl $salaire est le departement $departement" )
    }



}


/*fun main(){
    
    val p1= Personne("oussama",20)
    val E1= employe(200.22,"oussama",20)
    val M1= Manager("dev full stack",200.22,"oussama",20)

p1.sePresenter()
E1.sePresenter()
M1.sePresenter()
E1.travailler()
M1.gererEquipe()    

    
}*/
