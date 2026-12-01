import io.github.oshai.kotlinlogging.KotlinLogging
import model.Item
import model.Note
import service.ItemService
import service.NoteItemService
import service.NoteService
import utils.ValidateInput
import utils.readNextBoolean
import utils.readNextInt
import utils.readNextLine
import java.io.File

var noteService = NoteService()
    private set
var itemService = ItemService()
    private set
var noteItemService = NoteItemService()
    private set
private val logger = KotlinLogging.logger {}

/** Entry point for the interactive notes and items console application. */
fun main() {
    logger.info { "Notes App Starting" }
    try {
        runMenu()
    } catch (_: java.io.EOFException) {
        logger.info { "Input closed. Exiting." }
    }
}

fun mainMenu(): Int {
    print(
        """ 
         > ----------------------------------
         > |        NOTE KEEPER APP         |
         > ----------------------------------
         > | NOTE MENU                      |
         > |   1) Add a note                |
         > |   2) List notes                |
         > |   3) Update a note             |
         > |   4) Delete a note             |
         > |   5) Archive a note            |
         > |   6) Search notes              |
         > |   7) Add item to note          |
         > |   8) View items for note       |
         > ----------------------------------
         > | ITEM MENU                      |
         > |  10) Add an item               |
         > |  11) List all items            |
         > |  12) Search items              |
         > |  13) Item report               |
         > |  14) Set completion            |
         > |  20) Save all                  |
         > |  21) Load all                  |
         > ----------------------------------
         > |   0) Exit                      |
         > ----------------------------------
         > """.trimMargin(">"),
    )
    return readNextInt("==>> ")
}

fun runMenu() {
    var input: Int
    do {
        input = mainMenu()
        when (input) {
            1 -> addNote()
            2 -> listNotes()
            3 -> updateNote()
            4 -> deleteNote()
            5 -> archiveNote()
            6 -> searchNotes()
            7 -> addItemToNote()
            8 -> viewItemsForNote()
            10 -> addItem()
            11 -> printItems(itemService.getItems())
            12 -> searchItems()
            13 -> itemReport()
            14 -> setItemCompletion()
            20 -> save()
            21 -> load()
            0 -> logger.info { "Notes App Exiting" }
            else -> println("Invalid Option")
        }
    } while (input != 0)
}

fun addNote() {
    val title = ValidateInput.readTitle()
    val body = readNextLine("Body: ")
    val priority = ValidateInput.readPriority()
    val category = ValidateInput.readCategory()
    val status = ValidateInput.readStatus()
    val tags = ValidateInput.readTags()

    noteService.addNote(
        Note(0, title, body, priority, category, false, status, tags),
    )

    println("Note added")
}

fun listNotes() {
    val notes =
        when (readNextInt("1) All  2) Active  3) Archived  4) Category  5) Priority: ")) {
            1 -> {
                noteService.getNotes()
            }

            2 -> {
                noteService.getActiveNotes()
            }

            3 -> {
                noteService.getArchivedNotes()
            }

            4 -> {
                noteService.getNotesByCategory(readNextLine("Category: "))
            }

            5 -> {
                noteService.getNotesByPriority(readNextInt("Priority: "))
            }

            else -> {
                println("Invalid option")
                return
            }
        }
    printNotes(notes)
}

fun updateNote() {
    val id = readNextInt("Enter ID: ")
    val title = ValidateInput.readTitle()
    val body = readNextLine("Body: ")
    val priority = ValidateInput.readPriority()
    val category = ValidateInput.readCategory()
    val status = ValidateInput.readStatus()
    val tags = ValidateInput.readTags()
    val isArchived = readNextBoolean("Archive the note (y/n): ")

    val updated = Note(id, title, body, priority, category, isArchived, status, tags)

    if (noteService.updateNote(id, updated)) {
        println("Updated")
    } else {
        println("Not found")
    }
}

fun deleteNote() {
    val id = readNextInt("Enter ID: ")

    if (noteService.deleteNote(id)) {
        noteItemService.removeLinksForNote(id)
        println("Deleted")
    } else {
        println("Not found")
    }
}

fun printNotes(notes: List<Note>) {
    println("Notes found: " + notes.size)
    notes.forEach { println(it) }
}

fun archiveNote() {
    val active = noteService.getActiveNotes()
    printNotes(active)
    if (active.isEmpty()) return
    val id = readNextInt("ID to archive: ")
    println(if (noteService.archiveNote(id)) "Archived" else "Active note not found")
}

fun save() {
    try {
        noteService.store()
        itemService.store()
        noteItemService.store()
        println("Notes, items and links saved")
    } catch (e: Exception) {
        println("Unable to save: " + e.message)
    }
}

fun load() {
    try {
        val loadedNotes = NoteService()
        val loadedItems = ItemService()
        val loadedLinks = NoteItemService()
        loadedNotes.load()
        // Older versions only saved notes. Both item files must exist or both be absent.
        if (File("items.json").exists() || File("note-items.json").exists()) {
            loadedItems.load()
            loadedLinks.load()
        }
        loadedLinks.removeInvalidLinks(loadedNotes.getNotes().map { it.id }.toSet(), loadedItems.getItems().map { it.id }.toSet())
        noteService = loadedNotes
        itemService = loadedItems
        noteItemService = loadedLinks
        println("Notes, items and links loaded")
    } catch (e: Exception) {
        println("Unable to load: " + e.message)
    }
}

fun searchNotes() {
    val query = readNextLine("Search title/body: ")
    val notes = noteService.searchNotesByContent(query)
    if (notes.isEmpty()) println("No notes found") else printNotes(notes)
}

fun addItem() {
    val description = readNextLine("Description: ").trim()
    if (description.isEmpty()) {
        println("Description cannot be empty")
        return
    }
    itemService.addItem(Item(description = description))
    println("Item added")
}

fun printItems(items: List<Item>) {
    println("Items found: " + items.size)
    items.forEach { println(it) }
}

fun searchItems() {
    val query = readNextLine("Search item description: ")
    printItems(itemService.searchItemsByContent(query))
}

fun itemReport() {
    println("Total: " + itemService.numberOfItems())
    println("Completed: " + itemService.numberOfCompletedItems())
    println("Incomplete: " + itemService.numberOfIncompleteItems())
}

fun setItemCompletion() {
    printItems(itemService.getItems())
    val id = readNextInt("Item ID: ")
    val completed = readNextBoolean("Completed (y/n): ")
    println(if (itemService.setCompleted(id, completed)) "Updated" else "Item not found")
}

fun addItemToNote() {
    printNotes(noteService.getNotes())
    val noteId = readNextInt("Note ID: ")
    if (noteService.findNoteById(noteId) == null) {
        println("Note not found")
        return
    }
    printItems(itemService.getItems())
    val itemId = readNextInt("Item ID: ")
    if (itemService.findItemById(itemId) == null) {
        println("Item not found")
        return
    }
    println(if (noteItemService.addItemToNote(noteId, itemId)) "Item linked" else "Already linked")
}

fun viewItemsForNote() {
    printNotes(noteService.getNotes())
    val noteId = readNextInt("Note ID: ")
    val note = noteService.findNoteById(noteId)
    if (note == null) {
        println("Note not found")
        return
    }
    println(note.title)
    printItems(noteItemService.getItemIdsForNote(noteId).mapNotNull { itemService.findItemById(it) })
}
