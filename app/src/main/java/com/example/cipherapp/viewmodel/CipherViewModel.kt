package com.example.cipherapp.viewmodel

import androidx.lifecycle.ViewModel
import com.example.cipherapp.crypto.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

enum class CipherType {
    CAESAR, VIGENERE, ROT13, XOR
}

enum class OperationType {
    ENCRYPT, DECRYPT
}

data class CipherUiState(
    val selectedCipher: CipherType = CipherType.CAESAR,
    val operation: OperationType = OperationType.ENCRYPT,
    val inputText: String = "",
    val key: String = "",
    val outputText: String = ""
)

class CipherViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(CipherUiState())
    val uiState: StateFlow<CipherUiState> = _uiState.asStateFlow()

    private val ciphers = mapOf(
        CipherType.CAESAR to CaesarCipher(),
        CipherType.VIGENERE to VigenereCipher(),
        CipherType.ROT13 to ROT13Cipher(),
        CipherType.XOR to XORCipher()
    )

    fun updateCipherType(type: CipherType) {
        _uiState.update { it.copy(selectedCipher = type, outputText = "") }
    }

    fun updateOperation(operation: OperationType) {
        _uiState.update { it.copy(operation = operation, outputText = "") }
    }

    fun updateInputText(text: String) {
        _uiState.update { it.copy(inputText = text, outputText = "") }
    }

    fun updateKey(key: String) {
        _uiState.update { it.copy(key = key, outputText = "") }
    }

    fun process() {
        val state = _uiState.value
        val cipher = ciphers[state.selectedCipher] ?: return

        // Validate input
        if (state.inputText.isEmpty()) {
            _uiState.update { it.copy(outputText = "Please enter text to process") }
            return
        }

        // ROT13 doesn't need a key
        if (state.selectedCipher != CipherType.ROT13 && state.key.isEmpty()) {
            _uiState.update { it.copy(outputText = "Please enter a key") }
            return
        }

        // Caesar cipher key validation
        if (state.selectedCipher == CipherType.CAESAR) {
            val shift = state.key.toIntOrNull()
            if (shift == null) {
                _uiState.update { it.copy(outputText = "Caesar cipher requires a numeric key") }
                return
            }
        }

        try {
            val result = when (state.operation) {
                OperationType.ENCRYPT -> cipher.encrypt(state.inputText, state.key)
                OperationType.DECRYPT -> cipher.decrypt(state.inputText, state.key)
            }
            _uiState.update { it.copy(outputText = result) }
        } catch (e: Exception) {
            _uiState.update { it.copy(outputText = "Error: ${e.message}") }
        }
    }

    fun clearAll() {
        _uiState.value = CipherUiState()
    }

    fun getCipherName(): String {
        return ciphers[_uiState.value.selectedCipher]?.name ?: ""
    }

    fun needsKey(): Boolean {
        return _uiState.value.selectedCipher != CipherType.ROT13
    }

    fun getKeyHint(): String {
        return when (_uiState.value.selectedCipher) {
            CipherType.CAESAR -> "Shift value (e.g., 3)"
            CipherType.VIGENERE -> "Keyword (e.g., SECRET)"
            CipherType.ROT13 -> "No key needed"
            CipherType.XOR -> "Key string"
        }
    }
}

