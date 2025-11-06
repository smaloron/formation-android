package fr.formation.android.retrofit

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import fr.formation.android.room_app.databinding.ActivityRetrofitBinding
import kotlinx.coroutines.launch
import java.lang.Exception

class RetrofitActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRetrofitBinding
    private lateinit var userAdapter: UserAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRetrofitBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        fetchUsers()
    }

    private fun setupRecyclerView() {
        userAdapter = UserAdapter(emptyList()) // On initialise avec une liste vide
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@RetrofitActivity)
            adapter = userAdapter
        }
    }

    private fun fetchUsers() {
        lifecycleScope.launch {
            try {
                // L'appel réseau est fait en arrière-plan
                val userList = RetrofitClient.apiService.getUsers()

                // Mise à jour de l'UI sur le thread principal
                userAdapter.updateUsers(userList)

            } catch (e: Exception) {
                // Gestion de l'erreur (ex: pas de connexion)
                Log.e("MainActivity", "Erreur réseau", e)
                Toast.makeText(
                    this@RetrofitActivity,
                    "Erreur: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }
}