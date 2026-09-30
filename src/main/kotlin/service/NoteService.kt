package service
val noteService = NoteService()

import model.Note

class NoteService {

    private val notes=ArrayList<Note>()
    private var lastId = 0
    private fun getId(): Int = lastId++

fun addNote(note: Note)  {
     note.id=getId()
     notes.add(note)
}

    fun getNotes(): List<Note> {
    return notes

    }
}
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
         > ==>> """.trimMargin(">"))
    return readlnOrNull()?.toIntOrNull() ?: -1
}

fun runMenu (){

    var input : Int
    do {
        input = mainMenu()
        when(input) {
            1 -> println("Add note will be coded here")
            2 -> println("List note will be coded here")
            3 -> println("Update note will be coded here")
            4 -> println("Delete note will be coded here")
            -1 -> println("Exiting App")
            else -> println("Invalid Option")
            1 -> addNote()
            2 -> listNotes()
        }
    } while (input != -1)
}

fun main(){
    runMenu()
}
fun addNote(){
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
}