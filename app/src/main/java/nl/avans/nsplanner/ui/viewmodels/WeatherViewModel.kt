package nl.avans.nsplanner.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import nl.avans.nsplanner.data.datasources.entities.WeatherInfo
import nl.avans.nsplanner.domain.usecases.GetCurrentWeatherInfoAtLocationUsecase
import nl.avans.nsplanner.domain.usecases.GetCurrentWeatherInfoAtTrackedLocationUsecase

class WeatherViewModel(
    private val getCurrentWeatherInfoAtLocation: GetCurrentWeatherInfoAtLocationUsecase,
    private val getCurrentWeatherInfoAtTrackedLocation: GetCurrentWeatherInfoAtTrackedLocationUsecase,
): ViewModel() {
    // Van een sealed class zijn alle subclasses bekend tijdens het compileren
    // Een sealed class kun je niet instantiëren
    sealed class UIState {
        object Loading: UIState()
        data class Success(val weatherInfo: WeatherInfo): UIState()
        data class Failure(val exception: Throwable): UIState()
    }

    private val _uiState = MutableStateFlow<UIState>(UIState.Loading)
    val uiState: StateFlow<UIState> = _uiState.asStateFlow()

    init {
        // Op het moment dat we het view model aanmaken zorgen we dat we de
        // data verversen
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            _uiState.value = UIState.Loading
            getCurrentWeatherInfoAtLocation().fold(
                onSuccess = { _uiState.value = UIState.Success(weatherInfo = it) },
                onFailure = { _uiState.value = UIState.Failure(exception = it) },
            )
        }
    }

    private var _trackCurrentWeatherInfoJob: Job? = null

    private val _isTracking = MutableStateFlow(_trackCurrentWeatherInfoJob?.isActive == true)
    val isTracking: StateFlow<Boolean> = _isTracking.asStateFlow()

    fun startTracking() {
        if (_trackCurrentWeatherInfoJob?.isActive == true) return

        _trackCurrentWeatherInfoJob = viewModelScope.launch {
            getCurrentWeatherInfoAtTrackedLocation().collect { result ->
                println(result)
                result.fold(
                    onSuccess = { _uiState.value = UIState.Success(weatherInfo = it) },
                    onFailure = { _uiState.value = UIState.Failure(exception = it) },
                )
            }
        }
        _isTracking.value = true
    }

    fun stopTracking() {
        _isTracking.value = false
        if (_trackCurrentWeatherInfoJob?.isActive == true) {
            _trackCurrentWeatherInfoJob?.cancel()
        }
    }
}