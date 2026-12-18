package io.github.temproapp.tv

import kotlin.test.Test
import kotlin.test.assertEquals

class PairingMessageTest {

    @Test
    fun showsWaitingTextUntilACodeArrives() {
        assertEquals("Requesting a pairing code...", pairingMessage(null))
        assertEquals("Requesting a pairing code...", pairingMessage(" "))
    }

    @Test
    fun showsTheCodeOnceAvailable() {
        assertEquals("Enter this code in the panel: 4F7K2Q", pairingMessage("4F7K2Q"))
    }
}
