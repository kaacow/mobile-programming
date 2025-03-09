package az.edu.bhos.todoapp.flows

import android.content.Context
import androidx.lifecycle.*
import az.edu.bhos.todoapp.data.DataResolver
import az.edu.bhos.todoapp.data.TodoRepository
import az.edu.bhos.todoapp.entities.TodoEntity
import kotlinx.coroutines.Job
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import java.util.UUID

class MainViewModel : ViewModel() {

    private lateinit var repository: TodoRepository

    private val _currentWeekday = MutableLiveData<String?>()
    val selectedWeekday: LiveData<String?> get() = _currentWeekday

    private val _todoList = MutableLiveData<List<TodoEntity>>(emptyList())
    val todos: LiveData<List<TodoEntity>> get() = _todoList

    private var dataObservation: Job? = null

    fun select(weekday: String?) {
        _currentWeekday.value = weekday
        observeTodos(weekday)
    }

    private fun observeTodos(weekday: String?) {
        dataObservation?.cancel("Starting new observation")

        dataObservation = repository.observeTodoEntries(weekday)
            .onEach { _todoList.value = it }
            .launchIn(viewModelScope)
    }

    fun add(title: String) {
        val day = selectedWeekday.value.orEmpty()
        if (title.isBlank() || day.isBlank()) return

        viewModelScope.launch {
            val uniqueId = UUID.randomUUID().toString()
            repository.saveTodo(TodoEntity(id = uniqueId, title = title, completed = false, weekday = day))
        }
    }

    fun setup(context: Context) {
        repository = DataResolver.getTodoRepository(context)
    }
}
