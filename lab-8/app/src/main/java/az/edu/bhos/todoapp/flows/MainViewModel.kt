package az.edu.bhos.todoapp.flows

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import az.edu.bhos.todoapp.data.DataResolver
import az.edu.bhos.todoapp.data.TodoRepository
import az.edu.bhos.todoapp.entities.TodoEntity
import kotlinx.coroutines.launch
import java.util.Date
import java.util.UUID

class MainViewModel : ViewModel() {

    private lateinit var todoRepo: TodoRepository

    private val _selectedWeekday: MutableLiveData<String?> = MutableLiveData(null)
    val selectedWeekday: LiveData<String?> get() = _selectedWeekday

    private val _todos: MutableLiveData<List<TodoEntity>> = MutableLiveData(emptyList())
    val todos: LiveData<List<TodoEntity>> get() = _todos

    fun setup(context: Context) {
        this.todoRepo = DataResolver.getTodoRepository()
        getTodos()
    }

    fun select(weekday: String?) {
        _selectedWeekday.postValue(weekday)
        getTodos()
    }

    private fun getTodos() {
        viewModelScope.launch {
            val allTodos = todoRepo.getTodos()
            val filteredTodos = if (_selectedWeekday.value.isNullOrEmpty()) {
                allTodos
            } else {
                allTodos.filter { it.weekday == _selectedWeekday.value }
            }
            _todos.postValue(filteredTodos)
        }
    }

    fun add(title: String) {
        if (title.isBlank() || _selectedWeekday.value.isNullOrEmpty()) return

        viewModelScope.launch {
            val newTodo = TodoEntity(
                id = UUID.randomUUID().toString(),
                title = title,
                completed = false,
                weekday = _selectedWeekday.value!!,
                date = Date()
            )
            todoRepo.saveTodo(newTodo)
            getTodos()
        }
    }
}
