package az.edu.bhos.todoapp.entities

data class TodoEntity(
    val id: String,
    val title: String,
    val completed: Boolean,
    val weekday: String
)