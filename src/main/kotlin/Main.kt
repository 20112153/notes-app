import io.github.oshai.kotlinlogging.KotlinLogging
import model.Note
import service.NoteService
import utils.readNextBoolean
import utils.readNextInt
import utils.readNextLine
import utils.ValidateInput

val noteService = NoteService()
private val logger = KotlinLogging.logger {}

fun main(){
    logger.info { "Notes App Starting" }
    runMenu()
}

fun mainMenu(): Int {
    print(""" 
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
         > |  20) Save notes                |
         > |  21) Load notes                |
         > ----------------------------------
         > |   0) Exit                      |
         > ----------------------------------
         > """.trimMargin(">"))
    return readNextInt("==>> ")
}

fun runMenu (){
    var input : Int
    do {
        input = mainMenu()
        when(input) {
            1 -> addNote()
            2 -> listNotes()
            3 -> updateNote()
            4 -> deleteNote()
            5 -> archiveNote()
            6 -> searchNotes()
            20 -> save()
            21 -> load()
            0 -> logger.info { "Notes App Exiting" }
            else -> println("Invalid Option")
        }
    } while (input != 0)
}

fun addNote(){
    val title = ValidateInput.readTitle()
    val body = readNextLine("Body: ")
    val priority = ValidateInput.readPriority()
    val category = ValidateInput.readCategory()
    val status = ValidateInput.readStatus()
    val tags = ValidateInput.readTags()

    noteService.addNote(
        Note(0, title, body, priority, category, false, status, tags)
    )

    println("Note added")
}

fun listNotes() {
    val notes = when (readNextInt("1) All  2) Active  3) Archived  4) Category  5) Priority: ")) {
        1 -> noteService.getNotes()
        2 -> noteService.getActiveNotes()
        3 -> noteService.getArchivedNotes()
        4 -> noteService.getNotesByCategory(readNextLine("Category: "))
        5 -> noteService.getNotesByPriority(readNextInt("Priority: "))
        else -> { println("Invalid option"); return }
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
        println("Notes saved")
    } catch (e: Exception) {
        println("Unable to save: " + e.message)
    }
}

fun load() {
    try {
        noteService.load()
        println("Notes loaded")
    } catch (e: Exception) {
        println("Unable to load: " + e.message)
    }
}
fun searchNotes() {
    val query = readNextLine("Search title/body: ")
    val notes = noteService.searchNotesByContent(query)
    if (notes.isEmpty()) println("No notes found") else printNotes(notes)
}