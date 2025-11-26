package me.dio.copa.mexico.domain.usecase

import me.dio.copa.mexico.domain.repositories.MatchesRepository
import javax.inject.Inject

class DisableNotificationUseCase @Inject constructor(
    private val repository: MatchesRepository
    ) {
    suspend operator fun invoke(id: String) {
        return repository.disableNotificationFor(id)
    }
}