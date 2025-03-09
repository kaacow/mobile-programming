package az.edu.bhos.todoapp.tools

import android.view.inputmethod.EditorInfo
import android.widget.EditText
import az.edu.bhos.todoapp.data.dto.TodoLocalDto
import az.edu.bhos.todoapp.entities.TodoEntity

fun EditText.onDone(callback: () -> Unit) {
    setOnEditorActionListener { _, actionId, _ ->
        if (actionId == EditorInfo.IME_ACTION_DONE) {
            callback.invoke()
            true
        }
        false
    }
}

fun TodoLocalDto.toEntity() = TodoEntity(id, title, completed, weekday)
