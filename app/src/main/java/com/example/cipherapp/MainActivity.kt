package com.example.cipherapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.cipherapp.ui.screens.CipherScreen
import com.example.cipherapp.ui.theme.CipherAppTheme
import com.example.cipherapp.viewmodel.CipherViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CipherAppTheme {
                val viewModel: CipherViewModel = viewModel()
                val uiState by viewModel.uiState.collectAsState()

                CipherScreen(
                    uiState = uiState,
                    onCipherTypeChange = viewModel::updateCipherType,
                    onOperationChange = viewModel::updateOperation,
                    onInputTextChange = viewModel::updateInputText,
                    onKeyChange = viewModel::updateKey,
                    onProcess = viewModel::process,
                    onClear = viewModel::clearAll,
                    needsKey = viewModel::needsKey,
                    getKeyHint = viewModel::getKeyHint,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}