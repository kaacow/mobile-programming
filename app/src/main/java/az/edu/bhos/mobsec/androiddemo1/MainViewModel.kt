package az.edu.bhos.mobsec.androiddemo1

import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel() {

    // TODO: convert counter value to MutableStateFlow
    private var clickCounter = 0

    fun incrementClickCounter() {
        clickCounter++
    }

    fun getClickCounter(): Int {
        return clickCounter
    }

    // TODO: implement observable searchCountry function
    fun searchCountry(query: String): List<String> {
        return query.takeIf { it.isNotEmpty() }
            ?.let { filterCountryData(it) }
            ?: emptyList()
    }

    private fun filterCountryData(query: String): List<String> {
        return CountryData.countries.filter { it.contains(query, ignoreCase = true) }
    }
}