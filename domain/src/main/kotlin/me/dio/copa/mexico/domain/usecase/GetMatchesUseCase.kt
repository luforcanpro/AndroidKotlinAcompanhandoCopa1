package me.dio.copa.mexico.domain.usecase

import kotlinx.coroutines.flow.Flow
import me.dio.copa.mexico.domain.model.Match
import me.dio.copa.mexico.domain.repositories.MatchesRepository
import javax.inject.Inject

class GetMatchesUseCase @Inject constructor(
    private val repository: MatchesRepository
) {
    suspend operator fun invoke(): Flow<List<Match>> {
        return repository.getMatches()
    }
}