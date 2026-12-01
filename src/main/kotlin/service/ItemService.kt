package service

import model.Item
import persistence.JSONSerializer
import persistence.Serializer
import java.io.File

/**
 * Handles items separately from notes.
 *
 * @property serializer Reads and writes the items file.
 */
class ItemService(
    private val serializer: Serializer = JSONSerializer(File("items.json")),
) {
    private var items = ArrayList<Item>()
    private var lastId = 0

    /** Adds an item and gives it the next available ID. */
    fun addItem(item: Item) {
        item.id = lastId++
        items.add(item.copy())
    }

    fun getItems(): List<Item> = items

    fun findItemById(id: Int): Item? = items.find { it.id == id }

    fun searchItemsByContent(content: String) = items.filter { it.description.contains(content, ignoreCase = true) }

    fun numberOfItems() = items.size

    fun numberOfCompletedItems() = items.count { it.isCompleted }

    fun numberOfIncompleteItems() = items.count { !it.isCompleted }

    /**
     * Changes the completion status of an item.
     *
     * @param id ID of the item.
     * @param completed Whether the item is complete.
     * @return True if the item was found.
     */
    fun setCompleted(
        id: Int,
        completed: Boolean,
    ): Boolean {
        val item = findItemById(id) ?: return false
        item.isCompleted = completed
        return true
    }

    fun load() {
        val loaded = serializer.read(Array<Item>::class.java)
        require(loaded.all { it.id in 0 until Int.MAX_VALUE }) { "Invalid item ID" }
        require(loaded.map { it.id }.distinct().size == loaded.size) { "Duplicate item IDs" }
        items = loaded.toCollection(ArrayList())
        lastId = (items.maxOfOrNull { it.id } ?: -1) + 1
    }

    fun store() {
        serializer.write(items.toTypedArray())
    }
}
