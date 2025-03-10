package az.edu.bhos.todoapp.flows

import android.view.View
import androidx.core.content.ContextCompat
import az.edu.bhos.todoapp.R

data class WeekdaySelectorBtns(
    val mondayBtn: View,
    val tuesdayBtn: View,
    val wednesdayBtn: View,
    val thursdayBtn: View,
    val fridayBtn: View,
    val saturdayBtn: View,
    val sundayBtn: View,
    val onSelect: (String) -> Unit
) {

    init {
        mondayBtn.setOnClickListener {
            onSelect("Monday")
            select(mondayBtn)
        }

        tuesdayBtn.setOnClickListener {
            onSelect("Tuesday")
            select(tuesdayBtn)
        }

        wednesdayBtn.setOnClickListener {
            onSelect("Wednesday")
            select(wednesdayBtn)
        }

        thursdayBtn.setOnClickListener {
            onSelect("Thursday")
            select(thursdayBtn)
        }

        fridayBtn.setOnClickListener {
            onSelect("Friday")
            select(fridayBtn)
        }

        saturdayBtn.setOnClickListener {
            onSelect("Saturday")
            select(saturdayBtn)
        }

        sundayBtn.setOnClickListener {
            onSelect("Sunday")
            select(sundayBtn)
        }
    }

    private fun deselectAll() {
        mondayBtn.background =
            ContextCompat.getDrawable(mondayBtn.context, R.drawable.bg_category_unselected)
        tuesdayBtn.background =
            ContextCompat.getDrawable(tuesdayBtn.context, R.drawable.bg_category_unselected)
        wednesdayBtn.background =
            ContextCompat.getDrawable(wednesdayBtn.context, R.drawable.bg_category_unselected)
        thursdayBtn.background =
            ContextCompat.getDrawable(thursdayBtn.context, R.drawable.bg_category_unselected)
        fridayBtn.background =
            ContextCompat.getDrawable(fridayBtn.context, R.drawable.bg_category_unselected)
        saturdayBtn.background =
            ContextCompat.getDrawable(saturdayBtn.context, R.drawable.bg_category_unselected)
        sundayBtn.background =
            ContextCompat.getDrawable(sundayBtn.context, R.drawable.bg_category_unselected)
    }

    private fun select(view: View?) {
        deselectAll()

        view ?: return

        view.background = ContextCompat.getDrawable(view.context, R.drawable.bg_category_selected)
    }

    fun select(weekday: String?) {
        val dayBtn: View? = when (weekday) {
            "Monday" -> {
                mondayBtn
            }

            "Tuesday" -> {
                tuesdayBtn
            }

            "Wednesday" -> {
                wednesdayBtn
            }

            "Thursday" -> {
                thursdayBtn
            }

            "Friday" -> {
                fridayBtn
            }

            "Saturday" -> {
                saturdayBtn
            }

            "Sunday" -> {
                sundayBtn
            }

            else -> {
                null
            }
        }
        select(dayBtn)
    }
}