package com.example.cipherapp.crypto

/**
 * Caesar Cipher implementation
 * Shifts each letter by a fixed number of positions in the alphabet
 */
class CaesarCipher : Cipher {
    override val name: String = "Caesar Cipher"

    override fun encrypt(plaintext: String, key: String): String {
        val shift = key.toIntOrNull() ?: 0
        return shift(plaintext, shift)
    }

    override fun decrypt(ciphertext: String, key: String): String {
        val shift = key.toIntOrNull() ?: 0
        return shift(ciphertext, -shift)
    }

    private fun shift(text: String, shift: Int): String {
        return text.map { char ->
            when {
                char.isUpperCase() -> {
                    val base = 'A'.code
                    ((char.code - base + shift).mod(26) + base).toChar()
                }
                char.isLowerCase() -> {
                    val base = 'a'.code
                    ((char.code - base + shift).mod(26) + base).toChar()
                }
                else -> char
            }
        }.joinToString("")
    }
}

