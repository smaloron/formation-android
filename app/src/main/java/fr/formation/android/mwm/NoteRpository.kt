package fr.formation.android.mwm

import fr.formation.android.room_app.database.Note
import fr.formation.android.room_app.database.NoteDao

/**
 * Le Repository est une couche d'abstraction entre les sources de données (ici, le DAO)
 * et le reste de l'application (le ViewModel).
 * C'est le "Single Source of Truth" (source de vérité unique) pour les données.
 */
class NoteRepository(private val noteDao: NoteDao) {

    /**
     * Récupère toutes les notes via le DAO.
     * La fonction est 'suspend' car elle appelle une fonction 'suspend' du DAO.
     */
    suspend fun getAllNotes(): List<Note> {
        return noteDao.getAllNotes()
    }

    /**
     * Insère une note via le DAO.
     * La fonction est 'suspend' car elle appelle une fonction 'suspend' du DAO.
     */
    suspend fun insert(note: Note) {
        noteDao.insert(note)
    }
}