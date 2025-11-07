package com.kreggscode.romanianalphabets.data.remote

import io.ktor.client.*
import io.ktor.client.engine.android.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.plugins.logging.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

@Serializable
data class ChatMessage(
    val role: String,
    val content: String
)

@Serializable
data class ChatRequest(
    val model: String = "openai",
    val messages: List<ChatMessage>,
    val temperature: Double = 1.0,
    val max_tokens: Int = 500
)

@Serializable
data class ChatChoice(
    val message: ChatMessage
)

@Serializable
data class ChatResponse(
    val choices: List<ChatChoice>
)

@Singleton
class PollinationsAIService @Inject constructor() {
    private val client = HttpClient(Android) {
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
                isLenient = true
            })
        }
        install(Logging) {
            level = LogLevel.INFO
        }
    }

    suspend fun sendChatMessage(
        messages: List<ChatMessage>,
        systemPrompt: String = "You are a helpful Romanian language and culture expert. You help users learn Romanian, understand Romanian culture, history, and traditions. Be friendly, informative, and encouraging."
    ): Result<String> {
        return try {
            val fullMessages = listOf(
                ChatMessage(role = "system", content = systemPrompt)
            ) + messages

            val response: HttpResponse = client.post("https://text.pollinations.ai/openai") {
                contentType(ContentType.Application.Json)
                setBody(
                    ChatRequest(
                        model = "openai",
                        messages = fullMessages,
                        temperature = 1.0,
                        max_tokens = 500
                    )
                )
            }

            val chatResponse = Json.decodeFromString<ChatResponse>(response.bodyAsText())
            val aiMessage = chatResponse.choices.firstOrNull()?.message?.content
                ?: "I apologize, but I couldn't generate a response. Please try again."

            Result.success(aiMessage)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun translateToRomanian(text: String): Result<String> {
        return try {
            val messages = listOf(
                ChatMessage(
                    role = "user",
                    content = "Translate this to Romanian: $text. Only provide the translation, no explanations."
                )
            )

            val response: HttpResponse = client.post("https://text.pollinations.ai/openai") {
                contentType(ContentType.Application.Json)
                setBody(
                    ChatRequest(
                        model = "openai",
                        messages = messages,
                        temperature = 1.0,
                        max_tokens = 200
                    )
                )
            }

            val chatResponse = Json.decodeFromString<ChatResponse>(response.bodyAsText())
            val translation = chatResponse.choices.firstOrNull()?.message?.content
                ?: "Translation unavailable"

            Result.success(translation)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun close() {
        client.close()
    }
}
