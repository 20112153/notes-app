package service

import model.Item
import persistence.JSONSerializer
import persistence.Serializer
import java.io.File

/** Owns item storage, search, counts and ID generation. */
class ItemService(
    private val serializer: Serializer = JSONSerializer(File("items.json")),
) {
    private var items = ArrayList<Item>()
    private var lastId = 0

    fun addItem(item: Item) {
        item.id = lastId++
        items.add(item)
    }

    fun getItems(): List<Item> = items

    fun findItemById(id: Int): Item? = items.find { it.id == id }

    fun searchItemsByContent(content: String) = items.filter { it.description.contains(content, ignoreCase = true) }

    fun numberOfItems() = items.size

    fun numberOfCompletedItems() = items.count { it.isCompleted }

    fun numberOfIncompleteItems() = items.count { !it.isCompleted }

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
        require(loaded.map { it.id }.distinct().size == loaded.size) { "Duplicate item IDs" }
        items = loaded.toCollection(ArrayList())
        lastId = (items.maxOfOrNull { it.id } ?: -1) + 1
    }

    fun store() {
        serializer.write(items.toTypedArray())
    }
}
