package com.kreggscode.romanianalphabets.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kreggscode.romanianalphabets.data.remote.ChatMessage
import com.kreggscode.romanianalphabets.data.repository.ChatRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val chatRepository: ChatRepository
) : ViewModel() {

    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun sendMessage(message: String) {
        if (message.isBlank()) return

        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            // Add user message
            val userMessage = ChatMessage(role = "user", content = message)
            _messages.value = _messages.value + userMessage

            // Send to AI
            chatRepository.sendMessage(message)
                .onSuccess { aiResponse ->
                    val aiMessage = ChatMessage(role = "assistant", content = aiResponse)
                    _messages.value = _messages.value + aiMessage
                }
                .onFailure { exception ->
                    _error.value = exception.message
                    // Add fallback message
                    val fallbackMessage = ChatMessage(
                        role = "assistant",
                        content = "I apologize, but I'm having trouble connecting right now. Please check your internet connection and try again. In the meantime, feel free to explore the Alphabets and Culture sections!"
                    )
                    _messages.value = _messages.value + fallbackMessage
                }

            _isLoading.value = false
        }
    }

    fun clearChat() {
        _messages.value = emptyList()
        chatRepository.clearHistory()
    }
}
