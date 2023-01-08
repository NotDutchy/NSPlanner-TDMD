package com.example.nsplanner.di

import com.example.nsplanner.datasources.DepartureInfoDataSource
import com.example.nsplanner.datasources.DepartureInfoDataSourceImpl
import com.example.nsplanner.datasources.network.DepartureInfoApiService
import com.example.nsplanner.datasources.repos.DepartureRepositoryImpl
import com.example.nsplanner.domain.repositories.DepartureRepository
import com.example.nsplanner.domain.usecases.GetAllDeparturesForStationUsecase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit): DepartureInfoApiService =
        retrofit.create(DepartureInfoApiService::class.java)

    @Provides
    @Singleton
    fun provideDataSource(
        departureInfoApiService: DepartureInfoApiService,
    ): DepartureInfoDataSource =
        DepartureInfoDataSourceImpl(departureInfoApiService)

    @Provides
    @Singleton
    fun provideDepartureRepository(
        departureInfoDatasource: DepartureInfoDataSource
    ): DepartureRepository =
        DepartureRepositoryImpl(departureInfoDatasource)

    @Provides
    @Singleton
    fun provideGetAllDeparturesForStation(departureRepository: DepartureRepository): GetAllDeparturesForStationUsecase =
        GetAllDeparturesForStationUsecase(departureRepository)
}