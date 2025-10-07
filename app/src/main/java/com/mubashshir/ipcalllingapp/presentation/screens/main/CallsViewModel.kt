package com.mubashshir.ipcalllingapp.presentation.screens.main


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mubashshir.ipcalllingapp.data.model.CallUser
import com.mubashshir.ipcalllingapp.data.repository.CallRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CallsViewModel @Inject constructor(
    private val callRepository: CallRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CallsUiState())
    val uiState: StateFlow<CallsUiState> = _uiState.asStateFlow()

    init {
        loadCalls()
    }

    private fun loadCalls() {
        viewModelScope.launch {
            callRepository.getRecentCalls().collect { calls ->
                _uiState.update { it.copy(calls = calls) }
            }
        }
    }
}

data class CallsUiState(
    val isLoading: Boolean = false,
    val calls: List<CallUser> = emptyList(),
    val error: String? = null
)