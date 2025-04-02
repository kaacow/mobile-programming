package kamal.allahveranli.data.local.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "todos")
data class TodoEntityDto(
    val title: String,
    val weekDay: String,
    val createdAt: String,
    @ColumnInfo(name = "is_completed") val isCompleted: Boolean,
    @PrimaryKey(autoGenerate = true) val id: Int
)