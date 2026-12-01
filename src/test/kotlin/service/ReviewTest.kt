package service

import model.Item
import model.Note
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import persistence.JSONSerializer
import persistence.XMLSerializer
import java.nio.file.Path

class ReviewTest {
    @TempDir
    lateinit var temp: Path

    @Test
    fun addingSameNoteTwiceKeepsDistinctIds() {
        val notes = NoteService()
        val note = Note(0, "Test", "Body", 1, "Home", false)
        notes.addNote(note)
        notes.addNote(note)
        assertEquals(listOf(0, 1), notes.getNotes().map { it.id })
    }

    @Test
    fun addingSameItemTwiceKeepsDistinctIds() {
        val items = ItemService()
        val item = Item(description = "Test")
        items.addItem(item)
        items.addItem(item)
        assertEquals(listOf(0, 1), items.getItems().map { it.id })
    }

    @Test
    fun duplicateIdsInFileDoNotReplaceNotes() {
        val serializer = JSONSerializer(temp.resolve("notes.json").toFile())
        val service = NoteService(serializer)
        service.addNote(Note(0, "Keep", "Body", 1, "Home", false))
        serializer.write(arrayOf(Note(0, "A", "", 1, "Home", false), Note(0, "B", "", 1, "Home", false)))
        assertThrows(IllegalArgumentException::class.java) { service.load() }
        assertEquals("Keep", service.findNoteById(0)?.title)
    }

    @Test
    fun missingFileDoesNotReplaceNotes() {
        val service = NoteService(JSONSerializer(temp.resolve("missing.json").toFile()))
        service.addNote(Note(0, "Keep", "", 1, "Home", false))
        assertThrows(Exception::class.java) { service.load() }
        assertEquals(1, service.numberOfNotes())
    }

    @Test
    fun itemAndLinkXmlRoundTrip() {
        val itemSerializer = XMLSerializer(temp.resolve("items.xml").toFile())
        val linkSerializer = XMLSerializer(temp.resolve("links.xml").toFile())
        val items = ItemService(itemSerializer)
        val links = NoteItemService(linkSerializer)
        items.addItem(Item(description = "Read", isCompleted = true))
        links.addItemToNote(1, 0)
        items.store()
        links.store()
        val loadedItems = ItemService(itemSerializer)
        val loadedLinks = NoteItemService(linkSerializer)
        loadedItems.load()
        loadedLinks.load()
        assertTrue(loadedItems.findItemById(0)!!.isCompleted)
        assertEquals(listOf(0), loadedLinks.getItemIdsForNote(1))
    }
}
