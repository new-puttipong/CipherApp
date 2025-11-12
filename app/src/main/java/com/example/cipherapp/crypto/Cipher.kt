package com.example.cipherapp.crypto

/**
 * Base interface for all cipher implementations
 */
interface Cipher {
    val name: String
    fun encrypt(plaintext: String, key: String): String
    fun decrypt(ciphertext: String, key: String): String
}

