package ie.setu
import io.github.oshai.kotlinlogging.KotlinLogging

import model.Note
import service.NoteService
import service.noteService
import utils.readNextInt

fun mainMenu(): Int {
    print(""" 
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
         > """.trimMargin(">"))
    return readNextInt("==>> ")
}


fun addNote() {
    print("Title: ")
    val title = readlnOrNull() ?: ""

    print("Body: ")
    val body = readlnOrNull() ?: ""

    print("Priority (1-5): ")
    val priority = readlnOrNull()?.toIntOrNull() ?: 1

    print("Category: ")
    val category = readlnOrNull() ?: ""

    noteService.addNote(
        Note(0, title, body, priority, category, false)
    )

    println("Note added")
    val noteService = NoteService()

    fun listNotes() {
        println(noteService.getNotes())
        fun deleteNote() {
            print("Enter ID to delete: ")
            val id = readln().toInt()

            if (noteService.deleteNote(id)) {
                println("Deleted")
            } else {
                println("Not found")
            }
            fun updateNote() {
                print("Enter ID to update: ")
                val id = readln().toInt()

                print("Title: ")
                val title = readlnOrNull() ?: ""

                print("Body: ")
                val body = readlnOrNull() ?: ""

                print("Priority (1-5): ")
                val priority = readlnOrNull()?.toIntOrNull() ?: 1

                print("Category: ")
                val category = readlnOrNull() ?: ""

                print("Is archived (y/n): ")
                val isArchived = when (readlnOrNull()?.lowercase()) {
                    "y", "yes", "true" -> true
                    else -> false
                }

                val updated = Note(id, title, body, priority, category, isArchived)

                if (noteService.updateNote(id, updated)) {
                    println("Updated")
                } else {
                    println("Not found")
                }
                fun updateNote() {
                    print("Enter ID to update: ")
                    val id = readln().toInt()

                    print("Title: ")
                    val title = readlnOrNull() ?: ""

                    print("Body: ")
                    val body = readlnOrNull() ?: ""

                    print("Priority (1-5): ")
                    val priority = readlnOrNull()?.toIntOrNull() ?: 1

                    print("Category: ")
                    val category = readlnOrNull() ?: ""

                    print("Is archived (y/n): ")
                    val isArchived = when (readlnOrNull()?.lowercase()) {
                        "y", "yes", "true" -> true
                        else -> false
                    }

                    val updated = Note(id, title, body, priority, category, isArchived)

                    if (noteService.updateNote(id, updated)) {
                        println("Updated")
                    } else {
                        println("Not found")
                    }
                }
                fun deleteNote() {
                    print("Enter ID to delete: ")
                    val id = readln().toInt()

                    if (noteService.deleteNote(id)) {
                        println("Deleted")
                    } else {
                        println("Not found")
                    }
                    private val logger = KotlinLogging.logger {}
                    import io.github.oshai.kotlinlogging.KotlinLogging
fun main() {
    logger.info { "Notes App Started" }
    val name = "Kotlin"
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    println("Hello, " + name + "!")

    for (i in 1..5) {
        //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
        // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
        println("i = $i")
        fun listNotes() {
            println(noteService.getNotes())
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
         > ==>> """.trimMargin(">")
                )
                return readlnOrNull()?.toIntOrNull() ?: -1
            }

            fun runMenu() {

                var input: Int
                do {
                    input = mainMenu()
                    when (input) {
                        1 -> println("Add note will be coded here")
                        2 -> println("List note will be coded here")
                        3 -> println("Update note will be coded here")
                        4 -> println("Delete note will be coded here")
                        -1 -> println("Exiting App")
                        1 -> addNote()
                        2 -> listNotes()
                        3 -> updateNote()
                        4 -> deleteNote()
                        else -> println("Invalid Option")
                    }
                } while (input != -1)
            }

            fun main() {
                runMenu()
            }


                            }
                        }

                    }
                }
            }
        }
    }
}
