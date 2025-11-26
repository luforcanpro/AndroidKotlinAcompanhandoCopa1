package me.dio.copa.mexico.data.di

import dagger.Binds
import dagger.Module
import me.dio.copa.mexico.data.repository.MatchesRepositoryImpl
import me.dio.copa.mexico.domain.repositories.MatchesRepository

@Module
interface DataModule {

    @Binds
    fun providesMatchesRepository(impl: MatchesRepositoryImpl): MatchesRepository
}
