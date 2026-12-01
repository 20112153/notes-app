package utils

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class ValidateInputTest {
    @Test fun statuses() {
        assertTrue(ValidateInput.isValidStatus("TODO"))
        assertTrue(ValidateInput.isValidStatus("doing"))
        assertTrue(ValidateInput.isValidStatus("done"))
        assertFalse(ValidateInput.isValidStatus("bad"))
    }

    @Test fun tagsAndTitle() {
        assertEquals(listOf("one", "two"), ValidateInput.parseTags("one, two, ,one"))
        assertFalse(ValidateInput.isValidTag(" "))
        assertFalse(ValidateInput.isValidTag("x".repeat(31)))
        assertTrue(ValidateInput.isValidTag("x"))
        assertFalse(ValidateInput.isValidTitle(" "))
    }
}
