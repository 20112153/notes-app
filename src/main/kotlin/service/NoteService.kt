package service

import model.Note
import persistence.JSONSerializer
import persistence.Serializer
import java.io.File

/** Manages the note collection, identifiers, search and persistence. */
class NoteService(
    private val serializer: Serializer = JSONSerializer(File("notes.json")),
) {
    private var notes = ArrayList<Note>()
    private var lastId = 0

    private fun getId(): Int = lastId++

    /** Adds a note, assigns a new ID and marks it active. */
    fun addNote(note: Note) {
        note.id = getId()
        note.isArchived = false
        notes.add(note)
    }

    fun getNotes(): List<Note> = notes

    fun deleteNote(id: Int): Boolean = notes.removeIf { it.id == id }

    /** Replaces a note while preserving its existing ID. */
    fun updateNote(
        id: Int,
        updated: Note,
    ): Boolean {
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

    /** Finds notes whose title or body contains the supplied text, ignoring case. */
    fun searchNotesByContent(content: String) =
        notes.filter {
            it.title.contains(content, ignoreCase = true) || it.body.contains(content, ignoreCase = true)
        }

    /** Restores saved notes and advances ID generation past the highest saved ID. */
    fun load() {
        val loaded = serializer.read(Array<Note>::class.java)
        require(loaded.map { it.id }.distinct().size == loaded.size) { "Duplicate note IDs" }
        notes = loaded.toCollection(ArrayList())
        lastId = (notes.maxOfOrNull { it.id } ?: -1) + 1
    }

    /** Writes the current notes to the configured serializer. */
    fun store() {
        serializer.write(notes.toTypedArray())
    }
}
