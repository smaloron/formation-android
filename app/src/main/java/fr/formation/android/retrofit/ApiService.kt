package fr.formation.android.retrofit

import fr.formation.android.retrofit.User
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {
    // La fonction est `suspend` pour être utilisée avec les coroutines
    @GET("users") // Endpoint relatif à l'URL de base
    suspend fun getUsers(): List<User>

    // Exemple avec un paramètre dans l'URL
    @GET("users/{id}") // ex: "users/1"
    suspend fun getUserById(@Path("id") userId: Long): User
}