package com.example.cipherapp.crypto

/**
 * ROT13 Cipher implementation
 * A special case of Caesar cipher with a fixed shift of 13
 * Encryption and decryption are the same operation
 */
class ROT13Cipher : Cipher {
    override val name: String = "ROT13 Cipher"

    override fun encrypt(plaintext: String, key: String): String {
        return rotate(plaintext)
    }

    override fun decrypt(ciphertext: String, key: String): String {
        return rotate(ciphertext)
    }

    private fun rotate(text: String): String {
        return text.map { char ->
            when {
                char.isUpperCase() -> {
                    val base = 'A'.code
                    ((char.code - base + 13) % 26 + base).toChar()
                }
                char.isLowerCase() -> {
                    val base = 'a'.code
                    ((char.code - base + 13) % 26 + base).toChar()
                }
                else -> char
            }
        }.joinToString("")
    }
}

