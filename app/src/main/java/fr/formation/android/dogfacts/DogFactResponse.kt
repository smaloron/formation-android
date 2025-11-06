package fr.formation.android.dogfacts

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

// Classe de plus haut niveau : représente l'objet JSON entier
@JsonClass(generateAdapter = true)
data class DogFactResponse(
    // La clé "data" dans le JSON correspond à une liste d'objets FactData
    @Json(name = "data")
    val data: List<FactData>
)

// Représente chaque objet dans le tableau "data"
@JsonClass(generateAdapter = true)
data class FactData(
    @Json(name = "id")
    val id: String,

    @Json(name = "type")
    val type: String,

    // La clé "attributes" correspond à un autre objet, notre classe FactAttributes
    @Json(name = "attributes")
    val attributes: FactAttributes
)

// Représente l'objet imbriqué "attributes" qui contient la clé "body"
@JsonClass(generateAdapter = true)
data class FactAttributes(
    // C'est la donnée que vous voulez récupérer !
    @Json(name = "body")
    val body: String
)