package com.example.cipherapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.cipherapp.R
import com.example.cipherapp.viewmodel.CipherType
import com.example.cipherapp.viewmodel.CipherUiState
import com.example.cipherapp.viewmodel.OperationType

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CipherScreen(
    uiState: CipherUiState,
    onCipherTypeChange: (CipherType) -> Unit,
    onOperationChange: (OperationType) -> Unit,
    onInputTextChange: (String) -> Unit,
    onKeyChange: (String) -> Unit,
    onProcess: () -> Unit,
    onClear: () -> Unit,
    needsKey: () -> Boolean,
    getKeyHint: () -> String,
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Cipher App") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            CipherSelectionCard(
                selectedCipher = uiState.selectedCipher,
                onCipherTypeChange = onCipherTypeChange
            )

            OperationSelectionCard(
                operation = uiState.operation,
                onOperationChange = onOperationChange
            )

            InputSection(
                inputText = uiState.inputText,
                key = uiState.key,
                onInputTextChange = onInputTextChange,
                onKeyChange = onKeyChange,
                needsKey = needsKey(),
                keyHint = getKeyHint(),
                operation = uiState.operation
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = onProcess,
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(16.dp)
                ) {
                    if (uiState.operation == OperationType.ENCRYPT) {
                        Icon(
                            imageVector = Icons.Filled.Lock,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                    } else {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_lock_open),
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        if (uiState.operation == OperationType.ENCRYPT) "Encrypt" else "Decrypt"
                    )
                }

                OutlinedButton(
                    onClick = onClear,
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(16.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Clear,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Clear")
                }
            }

            if (uiState.outputText.isNotEmpty()) {
                OutputSection(outputText = uiState.outputText)
            }
        }
    }
}

@Composable
fun CipherSelectionCard(
    selectedCipher: CipherType,
    onCipherTypeChange: (CipherType) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Select Cipher Algorithm",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                CipherType.entries.forEach { type ->
                    FilterChip(
                        selected = selectedCipher == type,
                        onClick = { onCipherTypeChange(type) },
                        label = {
                            Text(
                                when (type) {
                                    CipherType.CAESAR -> "Caesar Cipher"
                                    CipherType.VIGENERE -> "Vigenère Cipher"
                                    CipherType.ROT13 -> "ROT13 Cipher"
                                    CipherType.XOR -> "XOR Cipher"
                                }
                            )
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}

@Composable
fun OperationSelectionCard(
    operation: OperationType,
    onOperationChange: (OperationType) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Select Operation",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = operation == OperationType.ENCRYPT,
                    onClick = { onOperationChange(OperationType.ENCRYPT) },
                    label = { Text("Encrypt") },
                    modifier = Modifier.weight(1f),
                    leadingIcon = {
                        if (operation == OperationType.ENCRYPT) {
                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                )

                FilterChip(
                    selected = operation == OperationType.DECRYPT,
                    onClick = { onOperationChange(OperationType.DECRYPT) },
                    label = { Text("Decrypt") },
                    modifier = Modifier.weight(1f),
                    leadingIcon = {
                        if (operation == OperationType.DECRYPT) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_lock_open),
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun InputSection(
    inputText: String,
    key: String,
    onInputTextChange: (String) -> Unit,
    onKeyChange: (String) -> Unit,
    needsKey: Boolean,
    keyHint: String,
    operation: OperationType,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Input",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            OutlinedTextField(
                value = inputText,
                onValueChange = onInputTextChange,
                label = {
                    Text(
                        if (operation == OperationType.ENCRYPT) "Plaintext" else "Ciphertext"
                    )
                },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3,
                maxLines = 6
            )

            if (needsKey) {
                OutlinedTextField(
                    value = key,
                    onValueChange = onKeyChange,
                    label = { Text("Key") },
                    placeholder = { Text(keyHint) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
            } else {
                Text(
                    text = "ℹ️ ROT13 doesn't require a key",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun OutputSection(
    outputText: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.tertiaryContainer
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Output",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onTertiaryContainer
            )

            Text(
                text = outputText,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onTertiaryContainer
            )
        }
    }
}

