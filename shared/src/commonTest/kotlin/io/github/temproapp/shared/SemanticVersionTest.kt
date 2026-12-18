package io.github.temproapp.shared

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class SemanticVersionTest {

    @Test
    fun parsesAPlainVersion() {
        assertEquals(SemanticVersion(1, 4, 0), SemanticVersion.parseOrNull("1.4.0"))
        assertEquals(SemanticVersion(10, 0, 23), SemanticVersion.parseOrNull(" 10.0.23 "))
    }

    @Test
    fun rejectsMalformedInput() {
        listOf("", "1", "1.4", "1.4.0.1", "1.x.0", "-1.0.0", "1..0", "1.4.0-beta", "99999999999.0.0")
            .forEach { assertNull(SemanticVersion.parseOrNull(it), "should reject '$it'") }
    }

    @Test
    fun rejectsLeadingZerosLikeSemVer() {
        listOf("01.4.0", "1.04.0", "1.4.00", "00.0.0")
            .forEach { assertNull(SemanticVersion.parseOrNull(it), "should reject '$it'") }
        assertEquals(SemanticVersion(0, 0, 0), SemanticVersion.parseOrNull("0.0.0"))
        assertEquals(SemanticVersion(1, 0, 10), SemanticVersion.parseOrNull("1.0.10"))
    }

    @Test
    fun rejectsNonAsciiDigits() {
        // Arabic-Indic digit one (U+0661) and fullwidth digit one (U+FF11).
        listOf("\u0661.0.0", "1.\uFF11.0", "1.0.\u0662")
            .forEach { assertNull(SemanticVersion.parseOrNull(it), "should reject '$it'") }
    }

    @Test
    fun ordersNumericallyNotLexicographically() {
        assertTrue(SemanticVersion(1, 10, 0) > SemanticVersion(1, 9, 9))
        assertTrue(SemanticVersion(2, 0, 0) > SemanticVersion(1, 99, 99))
        assertEquals(0, SemanticVersion(1, 2, 3).compareTo(SemanticVersion(1, 2, 3)))
    }

    @Test
    fun clientMustBeAtLeastTheServerMinimum() {
        val minimum = SemanticVersion(1, 4, 0)
        assertTrue(SemanticVersion(1, 4, 0).satisfies(minimum))
        assertTrue(SemanticVersion(1, 5, 0).satisfies(minimum))
        assertFalse(SemanticVersion(1, 3, 9).satisfies(minimum))
    }

    @Test
    fun rendersAsText() {
        assertEquals("1.4.0", SemanticVersion(1, 4, 0).toString())
    }

    @Test
    fun rejectsNegativeComponents() {
        assertFailsWith<IllegalArgumentException> { SemanticVersion(-1, 0, 0) }
    }
}
