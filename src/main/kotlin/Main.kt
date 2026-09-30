package ie.setu

import io.github.oshai.kotlinlogging.KotlinLogging
import model.Note
import service.noteService
import utils.readNextBoolean
import utils.readNextInt
import utils.readNextString

private val logger = KotlinLogging.logger {}

fun mainMenu(): Int {
    print(
        """
         > ----------------------------------
         > |        NOTE KEEPER APP         |
         > ----------------------------------
         > | NOTE MENU                      |
         > |   1) Add a note                |
         > |   2) List all notes            |
         > |   3) Update a note             |
         > |   4) Delete a note             |
         > ----------------------------------
         > |   0) Exit                      |
         > ----------------------------------
         > """.trimMargin(">")
    )

    return readNextInt("==>> ")
}

fun addNote() {
    val title = readNextString("Title: ")
    val body = readNextString("Body: ")
    val priority = readNextInt("Priority (1-5): ")
    val category = readNextString("Category: ")

    noteService.addNote(
        Note(0, title, body, priority, category, false)
    )

    println("Note added")
}

fun listNotes() {
    noteService.getNotes().forEach {
        println(it)
    }
}

fun updateNote() {
    val id = readNextInt("Enter ID to update: ")

    val title = readNextString("Title: ")

    val body = readNextString("Body: ")

    val priority = readNextInt("Priority (1-5): ")

    val category = readNextString("Category: ")

    val isArchived = readNextBoolean("Is archived (y/n): ")

    val updated = Note(
        id,
        title,
        body,
        priority,
        category,
        isArchived
    )

    if (noteService.updateNote(id, updated)) {
        println("Updated")
    } else {
        println("Not found")
    }
}

fun deleteNote() {
    val id = readNextInt("Enter ID to delete: ")

    if (noteService.deleteNote(id)) {
        println("Deleted")
    } else {
        println("Not found")
    }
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
            0 -> println("Exiting App")
            else -> println("Invalid Option")
        }

    } while (input != 0)
}

fun main() {
    logger.info { "Notes App Started" }
    runMenu()
}
