package service

import model.Note
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import persistence.JSONSerializer
import persistence.Serializer
import persistence.XMLSerializer
import java.nio.file.Path

class PersistenceTest {
    @TempDir
    lateinit var temp: Path

    private fun roundTrip(serializer: Serializer) {
        val original = NoteService(serializer)
        original.addNote(Note(0, "One", "First", 1, "Home", false, "doing", listOf("tag1", "tag2")))
        original.addNote(Note(0, "Two", "Second", 2, "Work", false))
        original.addNote(Note(0, "Three", "Third", 3, "College", false))
        original.archiveNote(2)
        original.deleteNote(1)
        original.store()
        val loaded = NoteService(serializer)
        loaded.load()
        assertEquals(original.getNotes(), loaded.getNotes())
        assertTrue(loaded.findNoteById(2)!!.isArchived)
        loaded.addNote(Note(0, "Four", "New", 4, "Work", false))
        assertEquals(listOf(0, 2, 3), loaded.getNotes().map { it.id })
    }

    @Test fun jsonRoundTrip() = roundTrip(JSONSerializer(temp.resolve("notes.json").toFile()))

    @Test fun xmlRoundTrip() = roundTrip(XMLSerializer(temp.resolve("notes.xml").toFile()))

    private fun emptyRoundTrip(serializer: Serializer) {
        val empty = NoteService(serializer)
        empty.store()
        val restored = NoteService(serializer)
        restored.load()
        assertTrue(restored.getNotes().isEmpty())
    }

    @Test fun emptyJsonRoundTrip() = emptyRoundTrip(JSONSerializer(temp.resolve("empty.json").toFile()))

    @Test fun emptyXmlRoundTrip() = emptyRoundTrip(XMLSerializer(temp.resolve("empty.xml").toFile()))

    @Test fun reportLists() {
        val service = NoteService()
        service.addNote(Note(0, "One", "First", 1, "Home", false, "doing", listOf("tag1", "tag2")))
        service.addNote(Note(0, "Two", "Second", 2, "Work", false))
        service.archiveNote(1)
        assertEquals(listOf(0), service.getActiveNotes().map { it.id })
        assertEquals(listOf(1), service.getArchivedNotes().map { it.id })
        assertEquals(listOf(0), service.getNotesByCategory("home").map { it.id })
        assertEquals(listOf(1), service.getNotesByPriority(2).map { it.id })
        assertTrue(service.getNotesByPriority(5).isEmpty())
        assertTrue(service.getNotesByCategory("Missing").isEmpty())
    }
}
