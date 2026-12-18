package io.github.temproapp

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class AppointmentSummaryTest {

    @Test
    fun describesEmptySingularAndPluralDays() {
        assertEquals("No appointments today", appointmentSummary(0))
        assertEquals("1 appointment today", appointmentSummary(1))
        assertEquals("12 appointments today", appointmentSummary(12))
    }

    @Test
    fun rejectsNegativeCounts() {
        assertFailsWith<IllegalArgumentException> { appointmentSummary(-1) }
    }
}
