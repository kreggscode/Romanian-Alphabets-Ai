package com.kreggscode.romanianalphabets.di

import com.kreggscode.romanianalphabets.data.remote.PollinationsAIService
import com.kreggscode.romanianalphabets.data.repository.ChatRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun providePollinationsAIService(): PollinationsAIService {
        return PollinationsAIService()
    }

    @Provides
    @Singleton
    fun provideChatRepository(aiService: PollinationsAIService): ChatRepository {
        return ChatRepository(aiService)
    }
}
