package model

/** A many-to-many association between a note and an item. */
data class NoteItem(
    val noteId: Int = 0,
    val itemId: Int = 0,
)
