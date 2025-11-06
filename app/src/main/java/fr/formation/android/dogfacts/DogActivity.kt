package fr.formation.android.dogfacts

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import androidx.lifecycle.lifecycleScope
import fr.formation.android.room_app.databinding.ActivityDogBinding
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDogBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDogBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Charger une information au démarrage de l'application
        fetchNewFact()

        // Attacher un listener au bouton pour charger une nouvelle information
        binding.newFactButton.setOnClickListener {
            fetchNewFact()
        }
    }

    private fun fetchNewFact() {
        // Lancement d'une coroutine liée au cycle de vie de l'activité
        lifecycleScope.launch {
            // Mettre à jour l'UI pour indiquer le chargement
            binding.progressBar.visibility = View.VISIBLE
            binding.newFactButton.isEnabled = false
            binding.factTextView.text = ""

            try {
                // Appel réseau via notre instance Retrofit
                val response = RetrofitInstance.api.getDogFact()

                val factBody = response.data.firstOrNull()?.attributes?.body

                if (factBody != null) {
                    binding.factTextView.text = factBody
                } else {
                    binding.factTextView.text = "Aucune information trouvée."
                }


            } catch (e: Exception) {
                // En cas d'erreur (pas de réseau, etc.), afficher un message d'erreur
                binding.factTextView.text = "Erreur de chargement : ${e.message}"
            } finally {
                // Quoi qu'il arrive (succès ou erreur), on nettoie l'UI
                binding.progressBar.visibility = View.GONE
                binding.newFactButton.isEnabled = true
            }
        }
    }
}