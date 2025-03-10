package az.edu.bhos.todoapp.flows

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import az.edu.bhos.todoapp.data.DataResolver
import az.edu.bhos.todoapp.data.TodoRepository
import az.edu.bhos.todoapp.entities.TodoEntity
import kotlinx.coroutines.Job
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    private lateinit var todoRepo: TodoRepository

    private val _selectedWeekday: MutableLiveData<String?> =
        MutableLiveData(null)

    val selectedWeekday: LiveData<String?>
        get() = _selectedWeekday

    private val _todos: MutableLiveData<List<TodoEntity>> = MutableLiveData(emptyList())
    val todos: LiveData<List<TodoEntity>>
        get() = _todos

    init {
        getTodos()
    }

    fun select(weekday: String?) {
        _selectedWeekday.postValue(weekday)
        getTodos()
    }

    private fun getTodos() {
        viewModelScope.launch {
            val todos = todoRepo.getTodos()
            _todos.postValue(todos)
        }
    }

    fun add(title: String) {
        // TODO: Implement this
        // TODO: do not save if title or weekday is empty
    }

    fun setup(context: Context) {
        this.todoRepo = DataResolver.getTodoRepository(context)
    }
}