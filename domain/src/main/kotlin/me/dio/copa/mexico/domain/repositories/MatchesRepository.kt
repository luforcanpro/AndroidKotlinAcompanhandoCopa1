package me.dio.copa.mexico.domain.repositories

import kotlinx.coroutines.flow.Flow
import me.dio.copa.mexico.domain.model.Match

interface MatchesRepository {
    suspend fun getMatches(): Flow<List<Match>>
    suspend fun enableNotificationFor(id: String)
    suspend fun disableNotificationFor(id: String)
}
