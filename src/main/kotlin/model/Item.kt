package model

/** An independent task, which may be associated with multiple notes. */
data class Item(
    var id: Int = 0,
    var description: String = "",
    var isCompleted: Boolean = false,
) {
    override fun toString(): String = "$id: $description [" + (if (isCompleted) "COMPLETE" else "OPEN") + "]"
}
