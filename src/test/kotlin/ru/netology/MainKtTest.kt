package ru.netology

import org.junit.Test

import org.junit.Assert.*

class MainKtTest {

    @Test
    fun cardFeeMastercardAmountMoreThanThreshold() {
        val amount = 150_000
        val previousTransferSum = 0
        val cardType = "Mastercard"

        val fee = cardFee(amount, previousTransferSum, cardType)

        assertEquals(470.0f, fee)
    }
}