package kamal.allahveranli.data.local

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import kamal.allahveranli.data.local.model.TodoEntityDto

class TodoLocalDataSourceImpl(
    private val todoDao: TodoDao,
    private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO
) : TodoLocalDataSource {

    override fun observeTodos(): Flow<List<TodoEntityDto>> {
        return todoDao.getTodos()
    }

    override suspend fun addTodo(todo: TodoEntityDto) {
        withContext(ioDispatcher) {
            todoDao.addTodo(todo)
        }
    }

    override suspend fun insertTodos(todos: List<TodoEntityDto>) {
        withContext(ioDispatcher) {
            todoDao.insertTodos(todos)
        }
    }
}