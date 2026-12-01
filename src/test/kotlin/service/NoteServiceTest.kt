package service

import model.Note
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test

class NoteServiceTest {
    private lateinit var empty: NoteService
    private lateinit var populated: NoteService

    private fun note(
        title: String = "Test",
        priority: Int = 1,
        category: String = "Work",
        archived: Boolean = false,
    ) = Note(0, title, "Body", priority, category, archived)

    @BeforeEach
    fun setUp() {
        empty = NoteService()
        populated = NoteService()
        populated.addNote(note("Test1", 1, "Work"))
        populated.addNote(note("Test2", 2, "Home", true))
        populated.addNote(note("Test3", 3, "College"))
        populated.addNote(note("Test4", 4, "Social", true))
    }

    @Nested
    inner class AddNotes {
        @Test fun addToEmptyIncreasesSize() {
            empty.addNote(note())
            assertEquals(1, empty.numberOfNotes())
        }

        @Test fun addToPopulatedIncreasesSize() {
            populated.addNote(note())
            assertEquals(5, populated.numberOfNotes())
        }

        @Test fun addStoresCorrectValues() {
            val value = note("Title", 3, "College")
            empty.addNote(value)
            assertEquals(value, empty.findNoteById(0))
        }

        @Test fun addResetsArchivedState() {
            empty.addNote(note(archived = true))
            assertFalse(empty.findNoteById(0)!!.isArchived)
        }

        @Test fun idsRemainUniqueAfterDeletion() {
            populated.deleteNote(1)
            populated.addNote(note())
            assertEquals(listOf(0, 2, 3, 4), populated.getNotes().map { it.id })
        }
    }

    @Nested
    inner class GetNotes {
        @Test fun emptyServiceReturnsEmptyList() = assertTrue(empty.getNotes().isEmpty())

        @Test fun populatedServiceReturnsEveryNote() = assertEquals(4, populated.getNotes().size)

        @Test fun findByIdWorksAfterRemoval() {
            populated.deleteNote(0)
            assertEquals("Test3", populated.findNoteById(2)?.title)
            assertNull(populated.findNoteById(0))
            assertNull(empty.findNoteById(0))
        }
    }

    @Nested
    inner class DeleteNotes {
        @Test fun deleteExistingReturnsTrue() = assertTrue(populated.deleteNote(1))

        @Test fun deleteMissingReturnsFalse() = assertFalse(populated.deleteNote(99))

        @Test fun deleteFromEmptyReturnsFalse() = assertFalse(empty.deleteNote(0))

        @Test fun deleteReducesSize() {
            populated.deleteNote(1)
            assertEquals(3, populated.numberOfNotes())
        }

        @Test fun deleteRemovesCorrectNoteAndKeepsOthers() {
            populated.deleteNote(1)
            assertNull(populated.findNoteById(1))
            assertEquals(listOf(0, 2, 3), populated.getNotes().map { it.id })
        }
    }

    @Nested
    inner class UpdateNotes {
        @Test fun updateExistingReturnsTrue() = assertTrue(populated.updateNote(1, note()))

        @Test fun updateMissingReturnsFalse() = assertFalse(populated.updateNote(99, note()))

        @Test fun updateEmptyReturnsFalse() = assertFalse(empty.updateNote(0, note()))

        @Test fun updateStoresValuesAndPreservesId() {
            val replacement = Note(99, "Changed", "New body", 5, "Work", true)
            assertTrue(populated.updateNote(1, replacement))
            assertEquals(Note(1, "Changed", "New body", 5, "Work", true), populated.findNoteById(1))
            assertEquals(4, populated.numberOfNotes())
        }
    }

    @Nested
    inner class CountsAndArchive {
        @Test fun emptyCountsAreZero() {
            assertEquals(0, empty.numberOfNotes())
            assertEquals(0, empty.numberOfActiveNotes())
            assertEquals(0, empty.numberOfArchivedNotes())
            assertEquals(0, empty.numberOfNotesByPriority(1))
            assertEquals(0, empty.numberOfNotesByCategory("Work"))
        }

        @Test fun archiveChangesCountsOnce() {
            assertEquals(4, populated.numberOfActiveNotes())
            assertTrue(populated.archiveNote(1))
            assertFalse(populated.archiveNote(1))
            assertFalse(populated.archiveNote(99))
            assertFalse(empty.archiveNote(0))
            assertEquals(3, populated.numberOfActiveNotes())
            assertEquals(1, populated.numberOfArchivedNotes())
        }

        @Test fun categoryAndPriorityCounts() {
            assertEquals(1, populated.numberOfNotesByCategory("Home"))
            assertEquals(1, populated.numberOfNotesByPriority(3))
            assertEquals(0, populated.numberOfNotesByCategory("Missing"))
            assertEquals(0, populated.numberOfNotesByPriority(5))
        }
    }
}
