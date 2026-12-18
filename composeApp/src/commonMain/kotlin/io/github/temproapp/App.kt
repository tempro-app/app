package io.github.temproapp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/** Root composable shared by Android, desktop and web. */
@Composable
fun App(appointmentsToday: Int = 0) {
    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text("tempro", style = MaterialTheme.typography.headlineMedium)
                Text(appointmentSummary(appointmentsToday))
            }
        }
    }
}

/** Human readable summary of today's appointments. */
fun appointmentSummary(count: Int): String {
    require(count >= 0) { "count must be non-negative" }
    return when (count) {
        0 -> "No appointments today"
        1 -> "1 appointment today"
        else -> "$count appointments today"
    }
}
