package com.example.antrean.verification

import kotlin.random.Random

object OtpGenerator {
    const val CODE_LENGTH = 4

    fun generate(): String =
        Random.nextInt(until = 10_000)
            .toString()
            .padStart(CODE_LENGTH, '0')
}
