package kamal.allahveranli.data.remote.model

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class GetTodosResponseDto(
    @SerializedName("completed")
    val completed: Boolean,
    @SerializedName("createdAt")
    val createdAt: String,
    @SerializedName("id")
    val id: String,
    @SerializedName("title")
    val title: String,
    @SerializedName("weekday")
    val weekday: String
)