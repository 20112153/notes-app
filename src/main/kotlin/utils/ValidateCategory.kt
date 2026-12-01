package utils

object ValidateCategory {
    val categories = listOf("Home", "Work", "College", "Social", "Hobbies")

    fun isValidCategory(category: String): Boolean = categories.any { it.equals(category.trim(), ignoreCase = true) }

    fun canonicalCategory(category: String): String? = categories.find { it.equals(category.trim(), ignoreCase = true) }
}
