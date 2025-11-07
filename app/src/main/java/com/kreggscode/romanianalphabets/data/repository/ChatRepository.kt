package com.kreggscode.romanianalphabets.data.repository

import com.kreggscode.romanianalphabets.data.remote.ChatMessage
import com.kreggscode.romanianalphabets.data.remote.PollinationsAIService
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ChatRepository @Inject constructor(
    private val aiService: PollinationsAIService
) {
    private val conversationHistory = mutableListOf<ChatMessage>()
    private val maxHistorySize = 5

    suspend fun sendMessage(userMessage: String): Result<String> {
        // Add user message to history
        conversationHistory.add(ChatMessage(role = "user", content = userMessage))

        // Keep only last 5 messages
        if (conversationHistory.size > maxHistorySize * 2) {
            conversationHistory.removeAt(0)
            conversationHistory.removeAt(0)
        }

        // Send to AI
        val result = aiService.sendChatMessage(conversationHistory)

        // Add AI response to history
        result.onSuccess { aiResponse ->
            conversationHistory.add(ChatMessage(role = "assistant", content = aiResponse))
        }

        return result
    }

    fun clearHistory() {
        conversationHistory.clear()
    }

    fun getHistory(): List<ChatMessage> = conversationHistory.toList()
}
