package com.example.prregionalle

interface Employe{
    fun travailler()
    fun calculersalaire(): Double

}
class developpeur(val heuresTravaillees : Int ): Employe{
    override fun travailler(){
        print("Le développeur est en train de coder")

    }
    override fun calculersalaire(): Double{


        return heuresTravaillees * 50.0
    }
    
    
}
class Managera(val prime : Double): Employe{
    override fun travailler(){
        println("Le manager est en train de coder")
    }
    override fun calculersalaire(): Double{
        return prime * 50.00
    }

}


/*fun main(){
    val d1= developpeur(200)
    val m1= Managera(600.00)
    d1.travailler()
    d1.calculersalaire()
    m1.travailler()
    m1.calculersalaire()


    val listeEmployes: MutableList<Employe> = mutableListOf()
    listeEmployes.add(d1)
    listeEmployes.add(m1)


    for (e in listeEmployes) {
        e.travailler()
        println("Salaire : ${e.calculersalaire()}")
    }





}*/