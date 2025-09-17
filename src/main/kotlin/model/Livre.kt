package model

import interfaces.Consultable
import interfaces.Empruntable
import exceptions.DocumentDejaEmprunteException
import exceptions.DocumentNonEmprunteException

class Livre(
    titre: String,
    anneePublication: Int,
    val auteur: String,
    val nbPages: Int,
    val genre: Genre
) : Document(titre, anneePublication), Empruntable, Consultable {

    constructor(titre: String, auteur: String, genre: Genre) :
            this(titre, 0, auteur, 100, genre)

    override var estEmprunte: Boolean = false

    override fun emprunter() {
        if (estEmprunte) {
            throw DocumentDejaEmprunteException()
        }
        estEmprunte = true
        println("Emprunt réussi !")
    }

    override fun rendre() {
        if (!estEmprunte) {
            throw DocumentNonEmprunteException()
        }
        estEmprunte = false
        println("Le livre est maintenant disponible.")
    }

    override fun consulter() {
        println("Vous consultez ce document.")
    }

    override fun afficherInfos() {
        println("Livre: \"$titre\", $auteur, $anneePublication, $nbPages pages, Genre: $genre" +
                if (estEmprunte) " (Emprunté)" else "")
    }
}