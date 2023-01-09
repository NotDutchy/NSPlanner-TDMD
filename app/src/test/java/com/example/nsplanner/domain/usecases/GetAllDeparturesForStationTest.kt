package com.example.nsplanner.domain.usecases

import com.example.nsplanner.domain.entities.Departure
import com.example.nsplanner.domain.repositories.DepartureRepository
import io.kotest.matchers.shouldBe
import io.mockk.clearAllMocks
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.junit.jupiter.api.BeforeEach

class GetAllDeparturesForStationTest {

    private val mockRepository: DepartureRepository = mockk()
    private val mockDeparture: Departure = mockk()

    private val useCase: GetAllDeparturesForStationUsecase = GetAllDeparturesForStationUsecase(mockRepository)
    private val departureList: List<Departure> = listOf(mockDeparture, mockDeparture, mockDeparture)

    @BeforeEach
    fun init() {
        clearAllMocks()
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun testGetAllDepartures() {
        coEvery {
            mockRepository.getAllStationDepartures(any())
        }.returns(Result.success(departureList))

        val result = runTest { useCase("ZWD") }

        result shouldBe Result.success(departureList)
    }
}