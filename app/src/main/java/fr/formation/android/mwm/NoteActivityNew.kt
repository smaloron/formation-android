package fr.formation.android.mwm

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import fr.formation.android.room_app.database.Note
import fr.formation.android.room_app.databinding.ActivityNoteNewBinding


class NoteActivityNew : AppCompatActivity(){
    // Utilisation de ViewBinding pour accéder aux vues de manière sûre
    private lateinit var binding: ActivityNoteNewBinding

    private val viewModel: NoteViewModel by viewModels ()

    private lateinit var noteAdapter: NoteAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Initialisation de ViewBinding
        binding = ActivityNoteNewBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupListeners()

        // Chargement initial des notes
        viewModel.loadNotes()
        // IMPORTANT: voir le point d'amélioration ci-dessous
        noteAdapter.updateNotes(viewModel.notes)
    }

    private fun setupRecyclerView() {
        noteAdapter = NoteAdapter(emptyList())
        binding.notesRecyclerView.apply {
            adapter = noteAdapter
            layoutManager = LinearLayoutManager(this@NoteActivityNew)
        }
    }

    private fun setupListeners() {
        binding.addNoteButton.setOnClickListener {
            val noteContent = binding.newNoteEditText.text.toString()
            if (noteContent.isNotBlank()) {
                val newNote = Note(content = noteContent)
                viewModel.addNote(newNote)

                // On vide le champ de texte
                binding.newNoteEditText.text.clear()

                // On recharge les notes pour voir la nouvelle ajoutée
                // C'est ici qu'on voit les limites du ViewModel actuel
                viewModel.loadNotes()
                noteAdapter.updateNotes(viewModel.notes)
            }
        }
    }
}