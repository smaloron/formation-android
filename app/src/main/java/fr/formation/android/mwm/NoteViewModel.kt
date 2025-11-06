package fr.formation.android.mwm



import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fr.formation.android.room_app.database.AppDatabase
import fr.formation.android.room_app.database.Note
import kotlinx.coroutines.launch

/**
 * Le ViewModel sert de pont entre le Repository (données) et l'UI (View).
 * Il contient la logique métier et expose l'état de l'UI.
 * Il survit aux changements de configuration (comme la rotation de l'écran).
 */
class NoteViewModel(application: Application) : AndroidViewModel(application) {


    private var repository: NoteRepository

    // ... (la LiveData pour les notes)

    init {
        // Le ViewModel crée ses propres dépendances
        val noteDao = AppDatabase.getDatabase(application).noteDao()
        repository = NoteRepository(noteDao)
        loadNotes()
    }

    // On va stocker la liste des notes ici. Pour l'instant, c'est une simple variable.
    var notes: List<Note> = emptyList()

    /**
     * Charge les notes depuis le repository en utilisant les coroutines.
     * viewModelScope est un CoroutineScope lié au cycle de vie du ViewModel.
     * La coroutine sera automatiquement annulée si le ViewModel est détruit.
     */
     fun loadNotes() {
        viewModelScope.launch {
            notes = repository.getAllNotes()
        }
    }

    /**
     * Insère une nouvelle note via le repository.
     */
     fun addNote(note: Note) {
        viewModelScope.launch {
            repository.insert(note)
        }
    }
}