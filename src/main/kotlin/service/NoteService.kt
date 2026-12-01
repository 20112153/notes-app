package service

import model.Note

class NoteService {
    private val notes = ArrayList<Note>()
    private var lastId = 0

    fun addNote(note: Note) {
        note.id = lastId++
        notes.add(note)
    }

    fun getNotes(): List<Note> = notes

    fun deleteNote(id: Int): Boolean = notes.removeIf { it.id == id }

    fun updateNote(id: Int, updated: Note): Boolean {
        val index = notes.indexOfFirst { it.id == id }
        if (index == -1) return false
        updated.id = id
        notes[index] = updated
        return true
    }
}