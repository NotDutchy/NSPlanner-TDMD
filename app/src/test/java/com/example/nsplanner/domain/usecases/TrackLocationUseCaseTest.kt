package com.example.nsplanner.domain.usecases


import android.location.Location as GPSLocation
import com.example.nsplanner.domain.repositories.LocationRepository
import io.kotest.matchers.shouldBe
import io.mockk.clearAllMocks
import io.mockk.core.ValueClassSupport.boxedValue
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.asFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.junit.jupiter.api.BeforeEach


class TrackLocationUseCaseTest {
    private val mockRepository: LocationRepository = mockk()
    private val mockLocation: GPSLocation = mockk()
    private val useCase: TrackLocationUsecase = TrackLocationUsecase(mockRepository)

    @BeforeEach
    fun init() {
        clearAllMocks()
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun testTrackLocation() = runTest {
        // Assign
        val locationResults = listOf(
            Result.success(mockLocation),
            Result.success(mockLocation),
            Result.success(mockLocation)
        ).asFlow()
        every { mockRepository.trackCurrentGPSLocation() } returns locationResults

        val useCase = TrackLocationUsecase(mockRepository)
        val expected = locationResults.map { it.getOrNull() }.filterNotNull().toList()
        val results = useCase().toList()

        // Assert
        expected shouldBe results
    }
}
