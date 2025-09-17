import model.Genre
import model.Livre
import model.Magazine
import exceptions.DocumentDejaEmprunteException
import exceptions.DocumentNonEmprunteException

fun main() {
    val livre1 = Livre("The Witcher", 1993, "Andrzej Sapkowski", 320, Genre.FANTASTIQUE)
    val livre2 = Livre("Harry Potter", "J.K. Rowling", Genre.ROMAN)
    val magazine = Magazine("Canard PC", 2023, 420)

    val documents = mutableListOf(livre1, livre2, magazine)

    println("--- Liste des documents ---")
    documents.forEach { it.afficherInfos() }

    println("\nConsultation du magazine \"${magazine.titre}\"...")
    magazine.consulter()

    println("\nTentative d'emprunt du livre \"${livre1.titre}\"...")
    try {
        livre1.emprunter()
    } catch (e: DocumentDejaEmprunteException) {
        println("ERREUR : ${e.message}")
    }

    println("\nTentative d'emprunt du livre \"${livre1.titre}\" à nouveau...")
    try {
        livre1.emprunter()
    } catch (e: DocumentDejaEmprunteException) {
        println("ERREUR : ${e.message}")
    }

    println("\nTentative de rendre le livre \"${livre2.titre}\" sans l'avoir emprunté...")
    try {
        livre2.rendre()
    } catch (e: DocumentNonEmprunteException) {
        println("ERREUR : ${e.message}")
    }

    println("\nRetour du livre \"${livre1.titre}\"...")
    try {
        livre1.rendre()
    } catch (e: DocumentNonEmprunteException) {
        println("ERREUR : ${e.message}")
    }
}