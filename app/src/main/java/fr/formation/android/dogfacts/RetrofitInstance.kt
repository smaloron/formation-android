package fr.formation.android.dogfacts

import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

object RetrofitInstance {

    private const val BASE_URL = "https://dogapi.dog"

    // Configuration de Moshi pour qu'il fonctionne bien avec Kotlin
    private val moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()

    // Création de l'instance Retrofit (lazy pour n'être initialisée qu'à la première utilisation)
    private val retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
    }

    // Création de l'instance du service API
    val api: ApiService by lazy {
        retrofit.create(ApiService::class.java)
    }
}