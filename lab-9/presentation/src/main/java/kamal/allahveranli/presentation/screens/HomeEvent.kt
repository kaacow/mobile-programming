package kamal.allahveranli.presentation.screens

sealed interface HomeEvent {

    data class OnTodoTextChanged(val newValue: String): HomeEvent

    data object OnNewTodoAdded: HomeEvent

    data class OnWeekDayClicked(val day: WeekDay): HomeEvent

    data object OnWeekDaysUnselected: HomeEvent

}