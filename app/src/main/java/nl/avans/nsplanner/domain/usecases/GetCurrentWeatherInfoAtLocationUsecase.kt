package nl.avans.nsplanner.domain.usecases

class GetCurrentWeatherInfoAtLocationUsecase(
    private val getLocation: GetLocationUsecase,
    private val getCurrentWeather: GetCurrentWeatherInfoUsecase,
) {
    suspend operator fun invoke() = getLocation().fold(
        onSuccess = { getCurrentWeather(it) },
        onFailure = { Result.failure(it) },
    )
}

