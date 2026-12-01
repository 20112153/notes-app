package service

import model.Item
import model.Note
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import persistence.JSONSerializer
import java.nio.file.Path

class NoteItemServiceTest {
    @TempDir
    lateinit var temp: Path

    @Test fun linksAreManyToManyWithoutDuplicates() {
        val links = NoteItemService()
        assertTrue(links.addItemToNote(0, 0))
        assertTrue(links.addItemToNote(0, 1))
        assertTrue(links.addItemToNote(1, 0))
        assertFalse(links.addItemToNote(0, 0))
        assertEquals(listOf(0, 1), links.getItemIdsForNote(0))
        assertEquals(listOf(0), links.getItemIdsForNote(1))
        assertEquals(listOf(0, 1), links.getNoteIdsForItem(0))
        assertTrue(links.getItemIdsForNote(9).isEmpty())
    }

    @Test fun deletionRemovesOnlyRelevantLinks() {
        val links = NoteItemService()
        links.addItemToNote(0, 0)
        links.addItemToNote(1, 0)
        links.removeLinksForNote(0)
        assertEquals(listOf(1), links.getNoteIdsForItem(0))
        links.removeInvalidLinks(setOf(1), emptySet())
        assertTrue(links.getNoteIdsForItem(0).isEmpty())
    }

    @Test fun courseExampleSurvivesSavingAndRestarting() {
        val noteFile = JSONSerializer(temp.resolve("notes.json").toFile())
        val itemFile = JSONSerializer(temp.resolve("items.json").toFile())
        val linkFile = JSONSerializer(temp.resolve("links.json").toFile())
        val notes = NoteService(noteFile)
        val items = ItemService(itemFile)
        val links = NoteItemService(linkFile)
        notes.addNote(Note(0, "Kotlin Assignment", "Assignment", 2, "College", false))
        notes.addNote(Note(0, "Weekly Tasks", "Tasks", 1, "Home", false))
        items.addItem(Item(description = "Complete JUnit tests"))
        items.addItem(Item(description = "Write README"))
        links.addItemToNote(0, 0)
        links.addItemToNote(0, 1)
        links.addItemToNote(1, 0)
        notes.store()
        items.store()
        links.store()

        val restoredNotes = NoteService(noteFile)
        val restoredItems = ItemService(itemFile)
        val restoredLinks = NoteItemService(linkFile)
        restoredNotes.load()
        restoredItems.load()
        restoredLinks.load()
        assertEquals("Kotlin Assignment", restoredNotes.findNoteById(0)?.title)
        assertEquals("Weekly Tasks", restoredNotes.findNoteById(1)?.title)
        assertEquals(
            listOf("Complete JUnit tests", "Write README"),
            restoredLinks.getItemIdsForNote(0).mapNotNull { restoredItems.findItemById(it)?.description },
        )
        assertEquals(
            listOf("Complete JUnit tests"),
            restoredLinks.getItemIdsForNote(1).mapNotNull { restoredItems.findItemById(it)?.description },
        )
    }

    @Test fun emptyLinksRoundTrip() {
        val serializer = JSONSerializer(temp.resolve("empty.json").toFile())
        NoteItemService(serializer).store()
        val restored = NoteItemService(serializer)
        restored.load()
        assertTrue(restored.getItemIdsForNote(0).isEmpty())
    }
}
