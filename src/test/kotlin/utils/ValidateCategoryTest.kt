package utils

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class ValidateCategoryTest {
    @Test fun validCategories() {
        ValidateCategory.categories.forEach { assertTrue(ValidateCategory.isValidCategory(it)) }
        assertEquals("Home", ValidateCategory.canonicalCategory(" home "))
    }

    @Test fun invalidCategories() {
        assertFalse(ValidateCategory.isValidCategory(""))
        assertFalse(ValidateCategory.isValidCategory("Invalid"))
        assertNull(ValidateCategory.canonicalCategory("Invalid"))
    }
}
