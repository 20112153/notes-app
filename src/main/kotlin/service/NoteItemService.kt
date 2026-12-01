package service

import model.NoteItem
import persistence.JSONSerializer
import persistence.Serializer
import java.io.File

/**
 * Keeps track of which items belong to which notes.
 *
 * @property serializer Reads and writes the links file.
 */
class NoteItemService(
    private val serializer: Serializer = JSONSerializer(File("note-items.json")),
) {
    private var noteItems = ArrayList<NoteItem>()

    /**
     * Links an existing item to a note without adding duplicates.
     *
     * @param noteId ID of the note.
     * @param itemId ID of the item.
     * @return True if a new link was added.
     */
    fun addItemToNote(
        noteId: Int,
        itemId: Int,
    ): Boolean {
        val link = NoteItem(noteId, itemId)
        if (link in noteItems) return false
        noteItems.add(link)
        return true
    }

    fun getItemIdsForNote(noteId: Int): List<Int> = noteItems.filter { it.noteId == noteId }.map { it.itemId }

    fun getNoteIdsForItem(itemId: Int): List<Int> = noteItems.filter { it.itemId == itemId }.map { it.noteId }

    fun removeLinksForNote(noteId: Int) {
        noteItems.removeIf { it.noteId == noteId }
    }

    fun removeInvalidLinks(
        validNoteIds: Set<Int>,
        validItemIds: Set<Int>,
    ) {
        noteItems.removeIf { it.noteId !in validNoteIds || it.itemId !in validItemIds }
    }

    fun load() {
        val loaded = serializer.read(Array<NoteItem>::class.java)
        noteItems = loaded.distinct().toCollection(ArrayList())
    }

    fun store() {
        serializer.write(noteItems.toTypedArray())
    }
}
