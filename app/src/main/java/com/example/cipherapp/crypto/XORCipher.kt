package com.example.cipherapp.crypto

/**
 * XOR Cipher implementation
 * Uses XOR operation with a key - encryption and decryption are the same
 */
class XORCipher : Cipher {
    override val name: String = "XOR Cipher"

    override fun encrypt(plaintext: String, key: String): String {
        if (key.isEmpty()) return plaintext
        return xor(plaintext, key)
    }

    override fun decrypt(ciphertext: String, key: String): String {
        if (key.isEmpty()) return ciphertext
        return xor(ciphertext, key)
    }

    private fun xor(text: String, key: String): String {
        return text.mapIndexed { index, char ->
            (char.code xor key[index % key.length].code).toChar()
        }.joinToString("")
    }
}

