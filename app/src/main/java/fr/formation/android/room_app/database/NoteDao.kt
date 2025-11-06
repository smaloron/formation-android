package fr.formation.android.room_app.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface NoteDao {
    // Récupère toutes les notes, ordonnées par ID descendant (les plus récentes en premier)
    @Query("SELECT * FROM note_table ORDER BY id DESC")
    fun getAllNotes(): List<Note>

    // Insère une nouvelle note
    @Insert
    fun insert(note: Note)
}