package kamal.allahveranli.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.ripple.rememberRipple
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen(
    state: HomeState,
    onUiEvent: (HomeEvent) -> Unit
) {

    Scaffold(
        modifier = Modifier.systemBarsPadding(),
        topBar = {
            HomeTopBar()
        },
        bottomBar = {
            HomeBottomBar(
                state = state,
                onUiEvent = onUiEvent
            )
        }
    ) { innerPadding ->
        Column(
            Modifier.padding(innerPadding)
        ) {
            LazyColumn {
                items(state.filteredTodos.size) {
                    TodoItem(text = state.filteredTodos[it].title)
                }
            }
            BasicTextField(
                modifier = Modifier
                    .padding(14.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color.Gray),
                value = state.newTodoText,
                keyboardOptions = KeyboardOptions(
                    imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(
                    onDone = {
                        onUiEvent(HomeEvent.OnNewTodoAdded)
                        onUiEvent(HomeEvent.OnTodoTextChanged(""))
                    }
                ),
                onValueChange = {
                    onUiEvent(HomeEvent.OnTodoTextChanged(it))
                }
            )
        }
    }
}


@Composable
fun HomeTopBar(
    modifier: Modifier = Modifier
) {
    Text(
        modifier = Modifier.padding(8.dp),
        text = "Doooit",
        fontWeight = FontWeight.Bold,
        fontSize = 28.sp
    )
}

@Composable
fun HomeBottomBar(
    state: HomeState,
    onUiEvent: (HomeEvent) -> Unit
) {
    Column {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                modifier = Modifier.weight(1f),
                text = "Choose weekday",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Button(
                onClick = {
                    onUiEvent(HomeEvent.OnWeekDaysUnselected)
                }
            ) {
                Text(
                    "Clear"
                )
            }
        }

        LazyRow(
            contentPadding = PaddingValues(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(WeekDay.entries.size) {
                WeekDayItem(
                    state = state,
                    name = WeekDay.entries[it].name,
                    onClick = {
                        onUiEvent(HomeEvent.OnWeekDayClicked(WeekDay.entries[it]))
                    }
                )
            }
        }
    }
}

@Composable
fun TodoItem(
    modifier: Modifier = Modifier,
    text: String
) {
    Row {
        Icon(
            imageVector = Icons.Default.Create,
            contentDescription = null
        )
        Text(
            modifier = Modifier.padding(2.dp),
            text = text,
            fontSize = 16.sp
        )
    }
}

@Composable
fun WeekDayItem(
    state: HomeState,
    name: String,
    onClick: () -> Unit
) {
    Text(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = rememberRipple(),
                onClick = onClick
            )
            .background(if (state.selectedWeekDay?.name?.lowercase() == name.lowercase()) Color.Green else Color.DarkGray)
            .padding(8.dp),
        text = name,
        color = Color.White
    )
}

enum class WeekDay {
    MONDAY,
    TUESDAY,
    WEDNESDAY,
    THURSDAY,
    FRIDAY,
    SATURDAY,
    SUNDAY
}