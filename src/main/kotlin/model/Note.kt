package model

/** A note with priority, category, archive state, status and tags. */
data class Note(
    var id: Int,
    var title: String,
    var body: String,
    var priority: Int,
    var category: String,
    var isArchived: Boolean,
    var status: String = "todo",
    var tags: List<String> = emptyList(),
) {
    override fun toString(): String {
        val archiveStatus = if (isArchived) "ARCHIVED" else "ACTIVE"
        return "$id: $title | $body | Priority: $priority | Category: $category [$archiveStatus] | Status: $status | Tags: " +
            tags.joinToString(", ")
    }
}
