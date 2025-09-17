package model

import interfaces.Consultable

class Magazine(
    titre: String,
    anneePublication: Int,
    val numero: Int
) : Document(titre, anneePublication), Consultable {

    override fun consulter() {
        println("Vous consultez ce document.")
    }

    override fun afficherInfos() {
        println("Magazine: \"$titre\", n°$numero, $anneePublication")
    }
}