package az.edu.bhos.mobsec.androiddemo1

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.conflate
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    private var _counter = MutableStateFlow(0)
    var counterFlow = _counter.asStateFlow()

    private val incrementEventChannel = Channel<Unit>()

    private val _filteredResults = MutableStateFlow<List<String>>(emptyList())
    val filteredResults = _filteredResults.asStateFlow()

    private val searchEventChannel = Channel<String>()

    init {
        viewModelScope.launch {
            incrementEventChannel
                .receiveAsFlow()
                .conflate()
                .collect {
                    _counter.update { it + 1 }
                    delay(1000L)
                }
        }

        viewModelScope.launch {
            searchEventChannel
                .receiveAsFlow()
                .collectLatest {
                    delay(1000L)
                    _filteredResults.emit(searchMatchingCountries(it))
                }
        }
    }

    fun increaseCounter() {
        viewModelScope.launch {
            incrementEventChannel.send(Unit)
        }
    }

    fun getCounterValue(): Int {
        return _counter.value
    }

    fun filterCountries(query: String) {
        if (query.isEmpty()) {
            _filteredResults.update { emptyList() }
        }

        viewModelScope.launch {
            searchEventChannel.send(query)
        }
    }

    private fun searchMatchingCountries(query: String): List<String> {
        if (query.isEmpty()) return emptyList()
        return CountryData.countries.filter { it.contains(query, ignoreCase = true) }
    }
}