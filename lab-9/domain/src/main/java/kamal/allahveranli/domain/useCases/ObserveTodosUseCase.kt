package kamal.allahveranli.domain.useCases

import kotlinx.coroutines.flow.Flow
import kamal.allahveranli.domain.model.Todo
import kamal.allahveranli.domain.repository.TodoRepository
import kotlin.coroutines.CoroutineContext

class ObserveTodosUseCase(
    private val repository: TodoRepository
) {

    fun observeTodos(): Flow<List<Todo>> {
        return repository.observeTodos()
    }

    suspend fun syncTodos() {
        repository.syncTodos()
    }

}