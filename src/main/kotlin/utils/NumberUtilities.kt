package utils

object NumberUtilities {
    fun isValidRange(
        number: Int,
        min: Int,
        max: Int,
    ): Boolean = number in min..max

    fun isValidPriority(priority: Int): Boolean = isValidRange(priority, 1, 5)
}
