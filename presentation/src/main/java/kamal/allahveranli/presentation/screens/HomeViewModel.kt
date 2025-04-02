package kamal.allahveranli.presentation.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kamal.allahveranli.domain.model.Todo
import kamal.allahveranli.domain.useCases.AddTodoUseCase
import kamal.allahveranli.domain.useCases.ObserveTodosUseCase
import java.time.Instant
import kotlin.random.Random

class HomeViewModel(
    private val observeTodosUseCase: ObserveTodosUseCase,
    private val addTodoUseCase: AddTodoUseCase,
) : ViewModel() {

    val uiState = MutableStateFlow(
        HomeState(
            todos = emptyList(),
            filteredTodos = emptyList(),
            newTodoText = "",
            selectedWeekDay = null
        )
    )

    init {
        viewModelScope.launch {
            observeTodosUseCase.syncTodos()

            observeTodosUseCase.observeTodos().collectLatest {
                uiState.update { old ->
                    old.copy(
                        todos = it,
                        filteredTodos = it
                    )
                }
            }
        }
    }

    fun handleEvent(event: HomeEvent) {

        when (event) {

            is HomeEvent.OnTodoTextChanged -> {
                viewModelScope.launch {
                    uiState.update { old ->
                        old.copy(
                            newTodoText = event.newValue
                        )
                    }
                }
            }

            HomeEvent.OnNewTodoAdded -> {
                viewModelScope.launch {
                    if (uiState.value.newTodoText.isNotBlank() && uiState.value.selectedWeekDay != null)
                        addTodoUseCase.addTodo(
                            todo = Todo(
                                id = Random.nextInt(),
                                title = uiState.value.newTodoText,
                                isCompleted = false,
                                createdAt = Instant.now(),
                                weekDay = uiState.value.selectedWeekDay!!.name
                            )
                        )
                }
            }

            is HomeEvent.OnWeekDayClicked -> {
                viewModelScope.launch {
                    uiState.update { old ->
                        old.copy(
                            selectedWeekDay = event.day,
                            filteredTodos = old.todos.filter {
                                it.weekDay.lowercase() == event.day.name.lowercase()
                            }
                        )
                    }
                }
            }

            HomeEvent.OnWeekDaysUnselected -> {
                viewModelScope.launch {
                    uiState.update { old ->
                        old.copy(
                            selectedWeekDay = null,
                            filteredTodos = old.todos
                        )
                    }
                }
            }
        }
    }
}