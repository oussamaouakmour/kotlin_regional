package com.example.prregionalle

enum class TypeOperation {
    DEPOT, RETRAIT
}
class Operation(
    val montant: Double,
    val type: TypeOperation,
    val date: String
) {
    fun afficher(): String {
        return "[$type] $montant Dh le $date"
    }
}
class CompteBancaire(
    val numero: String,
    val proprietaire: String,
    var solde: Double
) {

    val historique = mutableListOf<Operation>()

    fun deposer(montant: Double) {
        solde += montant
        historique.add(Operation(montant, TypeOperation.DEPOT, "2025-01-10"))
    }

    fun retirer(montant: Double) {
        if (solde >= montant) {
            solde -= montant
            historique.add(Operation(montant, TypeOperation.RETRAIT, "2025-01-10"))
        } else {
            println("Solde insuffisant")
        }
    }

    fun afficherHistorique() {
        for (op in historique) {
            println(op.afficher())
        }
    }

    fun afficherDetails() {
        println("Compte $numero - $proprietaire - Solde : $solde Dh")
    }
}
class Banque(val nom: String) {

    val comptes = mutableListOf<CompteBancaire>()

    fun ajouterCompte(compte: CompteBancaire) {
        comptes.add(compte)
    }

    fun rechercherCompte(numero: String): CompteBancaire? {
        for (c in comptes) {
            if (c.numero == numero) {
                return c
            }
        }
        return null
    }

    fun afficherComptes() {
        for (c in comptes) {
            c.afficherDetails()
        }
    }

    fun transferer(from: CompteBancaire, to: CompteBancaire, montant: Double) {
        if (from.solde >= montant) {
            from.retirer(montant)
            to.deposer(montant)
        } else {
            println("Solde insuffisant pour le transfert")
        }
    }

    // 🎁 Bonus
    fun totalDesSoldes(): Double {
        var total = 0.0
        for (c in comptes) {
            total += c.solde
        }
        return total
    }
}
fun main() {

    val banque = Banque("Banque Nationale")

    val c1 = CompteBancaire("001", "tarik", 1000.0)
    val c2 = CompteBancaire("002", "marwa", 500.0)

    banque.ajouterCompte(c1)
    banque.ajouterCompte(c2)

    c1.deposer(300.0)
    c2.retirer(200.0)

    banque.transferer(c1, c2, 400.0)

    c1.afficherDetails()
    c1.afficherHistorique()

    println("------")

    c2.afficherDetails()
    c2.afficherHistorique()

    println("Total des soldes : " + banque.totalDesSoldes())
}
