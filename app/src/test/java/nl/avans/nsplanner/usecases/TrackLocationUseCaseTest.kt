package nl.avans.nsplanner.usecases


import android.location.Location
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.asLiveData
import com.example.nsplanner.datasources.repos.LocationRepo

import com.example.nsplanner.domain.usecases.TrackLocationUsecase
import io.kotest.assertions.any
import io.kotest.inspectors.runTest
import io.kotest.matchers.shouldBe
import io.mockk.clearAllMocks
import io.mockk.coEvery
import io.mockk.core.ValueClassSupport.boxedValue
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.junit.jupiter.api.BeforeEach


class TrackLocationUseCaseTest {

    private val mockRepository: LocationRepo = mockk()
    private val mockLocation: Location = mockk()

    private val useCase: TrackLocationUsecase = TrackLocationUsecase(mockRepository)

    @BeforeEach
    fun init() {
        clearAllMocks()
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun testTrackLocation() {
        coEvery {
            mockRepository.trackCurrentGPSLocation().map { it.getOrNull() }.filterNotNull().boxedValue
        }.returns(Result.success(mockLocation))

        val result = runBlocking {useCase().boxedValue}

        result shouldBe Result.success(mockLocation)
    }
}
