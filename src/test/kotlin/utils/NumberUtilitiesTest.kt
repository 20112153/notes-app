package utils

import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class NumberUtilitiesTest {
    @Test fun priorityBoundaries() {
        assertFalse(NumberUtilities.isValidPriority(0))
        assertTrue(NumberUtilities.isValidPriority(1))
        assertTrue(NumberUtilities.isValidPriority(3))
        assertTrue(NumberUtilities.isValidPriority(5))
        assertFalse(NumberUtilities.isValidPriority(6))
    }
}
