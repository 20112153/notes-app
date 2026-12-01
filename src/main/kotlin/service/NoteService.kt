package service

import model.Note
import persistence.Serializer
import persistence.JSONSerializer
import java.io.File

class NoteService(private val serializer: Serializer = JSONSerializer(File("notes.json"))) {

    private var notes = ArrayList<Note>()
    private var lastId = 0
    private fun getId(): Int = lastId++

    fun addNote(note: Note) {
        note.id = getId()
        note.isArchived = false
        notes.add(note)
    }

    fun getNotes(): List<Note> {
        return notes
    }

    fun deleteNote(id: Int): Boolean {
        return notes.removeIf { it.id == id }
    }

    fun updateNote(id: Int, updated: Note): Boolean {
        val index = notes.indexOfFirst { it.id == id }
        if (index != -1) {
            updated.id = id
            notes[index] = updated
            return true
        }
        return false
    }
    fun findNoteById(id: Int): Note? = notes.find { it.id == id }

    fun archiveNote(id: Int): Boolean {
        for (note in notes) {
            if (note.id == id && !note.isArchived) {
                note.isArchived = true
                return true
            }
        }
        return false
    }

    fun numberOfNotes(): Int = notes.size

    fun numberOfArchivedNotes() = notes.count { it.isArchived }

    fun numberOfActiveNotes() = notes.count { !it.isArchived }

    fun numberOfNotesByCategory(category: String) = notes.count { it.category.equals(category, ignoreCase = true) }

    fun numberOfNotesByPriority(priority: Int) = notes.count { it.priority == priority }

    fun getActiveNotes() = notes.filter { !it.isArchived }

    fun getArchivedNotes() = notes.filter { it.isArchived }

    fun getNotesByCategory(category: String) = notes.filter { it.category.equals(category, ignoreCase = true) }

    fun getNotesByPriority(priority: Int) = notes.filter { it.priority == priority }

    fun searchNotesByContent(content: String) = notes.filter {
        it.title.contains(content, ignoreCase = true) || it.body.contains(content, ignoreCase = true)
    }

    fun load() {
        val loaded = serializer.read(Array<Note>::class.java)
        require(loaded.map { it.id }.distinct().size == loaded.size) { "Duplicate note IDs" }
        notes = loaded.toCollection(ArrayList())
        lastId = (notes.maxOfOrNull { it.id } ?: -1) + 1
    }

    fun store() {
        serializer.write(notes.toTypedArray())
    }
}