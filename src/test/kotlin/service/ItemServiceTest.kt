package service

import model.Item
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import persistence.JSONSerializer
import java.nio.file.Path

class ItemServiceTest {
    @TempDir
    lateinit var temp: Path

    @Test fun addSearchAndCountItems() {
        val service = ItemService()
        service.addItem(Item(description = "Write README"))
        service.addItem(Item(description = "Complete JUnit tests", isCompleted = true))
        assertEquals(2, service.numberOfItems())
        assertEquals(1, service.numberOfCompletedItems())
        assertEquals(1, service.numberOfIncompleteItems())
        assertEquals(0, service.findItemById(0)?.id)
        assertNull(service.findItemById(99))
        assertEquals(listOf(0), service.searchItemsByContent("readme").map { it.id })
        assertTrue(service.searchItemsByContent("missing").isEmpty())
    }

    @Test fun updateCompletion() {
        val service = ItemService()
        service.addItem(Item(description = "Task"))
        assertTrue(service.setCompleted(0, true))
        assertFalse(service.setCompleted(99, true))
        assertEquals(1, service.numberOfCompletedItems())
        assertEquals(0, service.numberOfIncompleteItems())
    }

    @Test fun loadedItemsKeepUniqueIds() {
        val serializer = JSONSerializer(temp.resolve("items.json").toFile())
        val original = ItemService(serializer)
        original.addItem(Item(description = "One", isCompleted = true))
        original.store()
        val restored = ItemService(serializer)
        restored.load()
        assertEquals(original.getItems(), restored.getItems())
        restored.addItem(Item(description = "Two"))
        assertEquals(listOf(0, 1), restored.getItems().map { it.id })
    }

    @Test fun emptyItemsRoundTrip() {
        val serializer = JSONSerializer(temp.resolve("empty.json").toFile())
        ItemService(serializer).store()
        val restored = ItemService(serializer)
        restored.load()
        assertTrue(restored.getItems().isEmpty())
    }
}
