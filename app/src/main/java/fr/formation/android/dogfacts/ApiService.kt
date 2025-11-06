package fr.formation.android.dogfacts

import retrofit2.http.GET

interface ApiService {
    // L'annotation @GET contient le chemin relatif de l'endpoint
    // par rapport à l'URL de base.
    @GET("/api/v2/facts?limit=1")
    // La fonction est marquée 'suspend' pour être appelée depuis une coroutine.
    // Le type de retour est notre data class. Retrofit & Moshi s'occuperont de la conversion.
    suspend fun getDogFact(): DogFactResponse
}