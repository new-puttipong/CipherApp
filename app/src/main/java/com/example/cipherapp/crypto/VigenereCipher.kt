package com.example.cipherapp.crypto

/**
 * Vigenère Cipher implementation
 * Uses a keyword to shift letters by different amounts
 */
class VigenereCipher : Cipher {
    override val name: String = "Vigenère Cipher"

    override fun encrypt(plaintext: String, key: String): String {
        if (key.isEmpty()) return plaintext
        return process(plaintext, key, true)
    }

    override fun decrypt(ciphertext: String, key: String): String {
        if (key.isEmpty()) return ciphertext
        return process(ciphertext, key, false)
    }

    private fun process(text: String, key: String, encrypt: Boolean): String {
        val normalizedKey = key.filter { it.isLetter() }.uppercase()
        if (normalizedKey.isEmpty()) return text

        var keyIndex = 0
        return text.map { char ->
            when {
                char.isUpperCase() -> {
                    val shift = normalizedKey[keyIndex % normalizedKey.length].code - 'A'.code
                    val actualShift = if (encrypt) shift else -shift
                    keyIndex++
                    val base = 'A'.code
                    ((char.code - base + actualShift).mod(26) + base).toChar()
                }
                char.isLowerCase() -> {
                    val shift = normalizedKey[keyIndex % normalizedKey.length].code - 'A'.code
                    val actualShift = if (encrypt) shift else -shift
                    keyIndex++
                    val base = 'a'.code
                    ((char.code - base + actualShift).mod(26) + base).toChar()
                }
                else -> char
            }
        }.joinToString("")
    }
}

