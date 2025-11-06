package fr.formation.android.livedata

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.activity.viewModels
import fr.formation.android.room_app.databinding.ActivityLiveDataCounterBinding

class LiveDataCounterActivity: AppCompatActivity() {
    private lateinit var binding: ActivityLiveDataCounterBinding
    private val viewModel: CounterViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLiveDataCounterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // L'Activity ne fait plus que notifier le ViewModel des actions
        binding.incrementButton.setOnClickListener {
            viewModel.incrementCounter()
        }

        // Et s'abonner aux changements d'état
        viewModel.count.observe(this) { newCount ->
            // Ce bloc est appelé automatiquement quand la valeur de 'count' change
            binding.counterTextView.text = newCount.toString()
        }
    }
}