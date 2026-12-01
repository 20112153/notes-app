package service

import model.Note
import persistence.JSONSerializer
import persistence.Serializer
import java.io.File

/**
 * Stores notes and handles the operations on them.
 *
 * @property serializer Reads and writes the notes file.
 * @constructor Creates an empty note service with the chosen file format.
 */
class NoteService(
    private val serializer: Serializer = JSONSerializer(File("notes.json")),
) {
    private var notes = ArrayList<Note>()
    private var lastId = 0

    private fun getId(): Int = lastId++

    /**
     * Adds a note with a new ID. New notes are active by default.
     *
     * @param note The note to add.
     */
    fun addNote(note: Note) {
        note.id = getId()
        note.isArchived = false
        notes.add(note.copy(tags = note.tags.toList()))
    }

    fun getNotes(): List<Note> = notes

    /** Removes the note with the given ID, returning false if it does not exist. */
    fun deleteNote(id: Int): Boolean = notes.removeIf { it.id == id }

    /**
     * Updates a note without changing its ID.
     *
     * @param id ID of the note to update.
     * @param updated New note details.
     * @return True if the note exists and was updated.
     */
    fun updateNote(
        id: Int,
        updated: Note,
    ): Boolean {
        val index = notes.indexOfFirst { it.id == id }
        if (index != -1) {
            updated.id = id
            notes[index] = updated.copy(tags = updated.tags.toList())
            return true
        }
        return false
    }

    /** Returns the matching note, or null if the ID does not exist. */
    fun findNoteById(id: Int): Note? = notes.find { it.id == id }

    /** Archives an active note. Already archived or missing notes return false. */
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

    /**
     * Searches the title and body without case sensitivity.
     *
     * @param content Text to search for.
     * @return The matching notes, or an empty list if there are no matches.
     */
    fun searchNotesByContent(content: String) =
        notes.filter {
            it.title.contains(content, ignoreCase = true) || it.body.contains(content, ignoreCase = true)
        }

    /** Restores saved notes and advances ID generation past the highest saved ID. */
    fun load() {
        val loaded = serializer.read(Array<Note>::class.java)
        require(loaded.all { it.id in 0 until Int.MAX_VALUE }) { "Invalid note ID" }
        require(loaded.map { it.id }.distinct().size == loaded.size) { "Duplicate note IDs" }
        notes = loaded.toCollection(ArrayList())
        lastId = (notes.maxOfOrNull { it.id } ?: -1) + 1
    }

    /** Writes the current notes to the configured serializer. */
    fun store() {
        serializer.write(notes.toTypedArray())
    }
}
