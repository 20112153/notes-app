package utils

object ValidateInput {
    val statuses = listOf("todo", "doing", "done")

    fun isValidStatus(status: String) = statuses.contains(status.trim().lowercase())

    fun isValidTitle(title: String) = title.isNotBlank()

    fun isValidTag(tag: String) = tag.isNotBlank() && tag.length <= 30

    fun parseTags(input: String) =
        input
            .split(",")
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .distinct()

    fun readPriority(): Int {
        while (true) {
            val value = readNextInt("Priority (1-5): ")
            if (NumberUtilities.isValidPriority(value)) return value
            println("Priority must be between 1 and 5.")
        }
    }

    fun readCategory(): String {
        while (true) {
            val value = readNextLine("Category (" + ValidateCategory.categories.joinToString(", ") + "): ")
            ValidateCategory.canonicalCategory(value)?.let { return it }
            println("Invalid category.")
        }
    }

    fun readTitle(): String {
        while (true) {
            val title = readNextLine("Title: ").trim()
            if (isValidTitle(title)) return title
            println("Title cannot be empty.")
        }
    }

    fun readStatus(): String {
        while (true) {
            val status = readNextLine("Status (todo/doing/done): ").trim().lowercase()
            if (isValidStatus(status)) return status
            println("Invalid status.")
        }
    }

    fun readTags(): List<String> {
        while (true) {
            val tags = parseTags(readNextLine("Tags (comma separated, blank for none): "))
            if (tags.all { isValidTag(it) }) return tags
            println("Each tag must be 1-30 characters.")
        }
    }
}
