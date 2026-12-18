package io.github.temproapp.tv

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.Surface
import androidx.tv.material3.Text

/**
 * In-salon TV screen. The final app pairs with a salon through a code shown on
 * screen and then rotates the current and next appointments in real time.
 */
class TvActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PairingScreen(code = null) }
    }
}

@Composable
fun PairingScreen(code: String?) {
    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier.padding(48.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                Text("tempro TV", style = MaterialTheme.typography.displaySmall)
                Text(pairingMessage(code), style = MaterialTheme.typography.headlineSmall)
            }
        }
    }
}

/** Text shown while the TV is waiting to be paired with a salon. */
fun pairingMessage(code: String?): String =
    if (code.isNullOrBlank()) "Requesting a pairing code..." else "Enter this code in the panel: $code"
