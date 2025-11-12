package com.example.cipherapp.crypto

/**
 * Example usage of cipher implementations
 * This file demonstrates how to use each cipher programmatically
 */
object CipherExamples {

    fun caesarExample() {
        val cipher = CaesarCipher()

        println("=== Caesar Cipher Example ===")
        val plaintext = "HELLO WORLD"
        val key = "3"

        val encrypted = cipher.encrypt(plaintext, key)
        println("Plaintext:  $plaintext")
        println("Key:        $key")
        println("Encrypted:  $encrypted")

        val decrypted = cipher.decrypt(encrypted, key)
        println("Decrypted:  $decrypted")
        println()
    }

    fun vigenereExample() {
        val cipher = VigenereCipher()

        println("=== Vigenère Cipher Example ===")
        val plaintext = "ATTACKATDAWN"
        val key = "LEMON"

        val encrypted = cipher.encrypt(plaintext, key)
        println("Plaintext:  $plaintext")
        println("Key:        $key")
        println("Encrypted:  $encrypted")

        val decrypted = cipher.decrypt(encrypted, key)
        println("Decrypted:  $decrypted")
        println()
    }

    fun rot13Example() {
        val cipher = ROT13Cipher()

        println("=== ROT13 Cipher Example ===")
        val plaintext = "HELLO WORLD"

        val encrypted = cipher.encrypt(plaintext, "")
        println("Plaintext:  $plaintext")
        println("Encrypted:  $encrypted")

        val decrypted = cipher.decrypt(encrypted, "")
        println("Decrypted:  $decrypted")
        println()
    }

    fun xorExample() {
        val cipher = XORCipher()

        println("=== XOR Cipher Example ===")
        val plaintext = "HELLO"
        val key = "SECRET"

        val encrypted = cipher.encrypt(plaintext, key)
        println("Plaintext:  $plaintext")
        println("Key:        $key")
        println("Encrypted:  ${encrypted.map { it.code.toString(16) }.joinToString(" ")}")

        val decrypted = cipher.decrypt(encrypted, key)
        println("Decrypted:  $decrypted")
        println()
    }

    @JvmStatic
    fun main(args: Array<String>) {
        caesarExample()
        vigenereExample()
        rot13Example()
        xorExample()
    }
}

