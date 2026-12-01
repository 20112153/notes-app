package service

import model.Note
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class LambdaTest {
    private fun service(): NoteService {
        val service = NoteService()
        service.addNote(Note(0, "Shopping", "Buy apples", 1, "Home", false))
        service.addNote(Note(0, "College", "Shopping list for class", 2, "College", false))
        service.addNote(Note(0, "Meeting", "Agenda", 3, "Work", false))
        return service
    }

    @Test fun emptyServiceHasNoActiveOrArchivedNotes() {
        val service = NoteService()
        assertTrue(service.getActiveNotes().isEmpty())
        assertTrue(service.getArchivedNotes().isEmpty())
        assertTrue(service.getNotesByCategory("Work").isEmpty())
    }

    @Test fun allActiveAndAllArchived() {
        val service = service()
        assertEquals(3, service.getActiveNotes().size)
        for (note in service.getNotes()) service.archiveNote(note.id)
        assertTrue(service.getActiveNotes().isEmpty())
        assertEquals(3, service.getArchivedNotes().size)
        assertEquals(0, service.numberOfActiveNotes())
    }

    @Test fun categoryAndPriorityMatchCounts() {
        val service = service()
        assertEquals(service.numberOfNotesByCategory("home"), service.getNotesByCategory("HOME").size)
        assertEquals(service.numberOfNotesByPriority(2), service.getNotesByPriority(2).size)
        assertTrue(service.getNotesByCategory("Other").isEmpty())
        assertTrue(service.getNotesByPriority(9).isEmpty())
    }

    @Test fun searchMatchesTitleAndBodyRegardlessOfCase() {
        assertEquals(listOf(0, 1), service().searchNotesByContent("SHOPPING").map { it.id })
    }

    @Test fun searchNoMatchOrEmptyService() {
        assertTrue(service().searchNotesByContent("Not present").isEmpty())
        assertTrue(NoteService().searchNotesByContent("Shopping").isEmpty())
    }
}
