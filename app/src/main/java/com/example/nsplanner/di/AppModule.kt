package com.example.nsplanner.di

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.room.Room
import com.example.nsplanner.R
import com.example.nsplanner.datasources.database.AppDatabase
import com.example.nsplanner.datasources.database.StationDao
import com.example.nsplanner.datasources.departure.DepartureInfoDataSource
import com.example.nsplanner.datasources.location.DepartureInfoDataSourceImpl
import com.example.nsplanner.datasources.location.LocationDataSource
import com.example.nsplanner.datasources.network.DepartureInfoApiService
import com.example.nsplanner.datasources.repos.DepartureRepositoryImpl
import com.example.nsplanner.datasources.repos.FusedLocationRepository
import com.example.nsplanner.domain.repositories.LocationRepository
import com.example.nsplanner.domain.repositories.DepartureRepository
import com.example.nsplanner.domain.usecases.GetAllDeparturesForStationUsecase
import com.example.nsplanner.domain.usecases.TrackLocationUsecase
import com.example.nsplanner.ui.navigation.Navigator
import com.example.nsplanner.ui.viewmodels.InfoScreenViewmodel
import com.example.nsplanner.ui.viewmodels.MapViewModel
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

/* This is a Dagger Hilt module. It is a class that provides dependencies for injection. */
@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase = Room
            .databaseBuilder(context, AppDatabase::class.java, "station-database")
            .allowMainThreadQueries()
            .fallbackToDestructiveMigration()
            .build()

    @Provides
    @Singleton
    fun provideDao(db: AppDatabase): StationDao = db.stationDao()

    @Provides
    @Singleton
    fun provideRetrofit(@ApplicationContext context: Context): Retrofit =
        Retrofit
            .Builder()
            .baseUrl(context.getString(R.string.api_baseurl))
            .addConverterFactory(GsonConverterFactory.create())
            .build()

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

    @Provides
    @Singleton
    fun provideLocationDatasource(
        @ApplicationContext context: Context
    ): LocationDataSource =
        LocationDataSource(context)

    @Provides
    @Singleton
    fun provideLocationRepo(
        dataSource: LocationDataSource
    ): LocationRepository =
        FusedLocationRepository(dataSource)

    @Provides
    @Singleton
    fun provideTrackLocationUsecase(
        repo: LocationRepository
    ): TrackLocationUsecase =
        TrackLocationUsecase(repo)

    @Provides
    @Singleton
    fun provideInfoViewmodel(
        usecase: GetAllDeparturesForStationUsecase,
        dao: StationDao
    ): InfoScreenViewmodel =
        InfoScreenViewmodel(usecase, dao)

    @Provides
    @Singleton
    fun provideMapViewModel(
        usecase: TrackLocationUsecase,
    ): MapViewModel =
        MapViewModel(usecase)
}