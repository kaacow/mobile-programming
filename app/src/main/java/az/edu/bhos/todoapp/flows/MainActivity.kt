package az.edu.bhos.todoapp.flows

import android.graphics.Paint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import az.edu.bhos.todoapp.R
import az.edu.bhos.todoapp.entities.TodoEntity
import az.edu.bhos.todoapp.tools.onDone

class MainActivity : AppCompatActivity() {

    private val viewModel: MainViewModel by lazy { MainViewModel() }

    private lateinit var clearBtn: View
    private lateinit var rvTodoList: RecyclerView
    private lateinit var weekdaySelector: View

    private lateinit var weekdaySelectorBtns: WeekdaySelectorBtns

    private lateinit var adapter: TodoListAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        viewModel.setup(this)

        viewModel.select(null) // no weekday selected

        adapter = TodoListAdapter(
            onAdd = {
                // TODO: add new todo
            },
            onToggleComplete = {
                // no action for now
            },
            onDelete = {
                // no action for now
            }
        )

        setupUI()

        rvTodoList.adapter = adapter
        rvTodoList.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)

        clearBtn.setOnClickListener {
            viewModel.select(null)
        }

        viewModel.selectedWeekday.observe(this) { weekday ->
            weekdaySelectorBtns.select(weekday)
        }

        viewModel.todos.observe(this) {
            adapter.setData(it)
        }
    }

    private fun setupUI() {
        clearBtn = findViewById(R.id.clearBtn)
        rvTodoList = findViewById(R.id.rvTodoList)
        weekdaySelector = findViewById(R.id.selector)
        setupWeekdayBtnView(weekdaySelector)
    }

    private fun setupWeekdayBtnView(container: View) {
        val mondayBtn: View = container.findViewById(R.id.mondayBtn)
        val tuesdayBtn: View = container.findViewById(R.id.tuesdayBtn)
        val wednesdayBtn: View = container.findViewById(R.id.wednesdayBtn)
        val thursdayBtn: View = container.findViewById(R.id.thursdayBtn)
        val fridayBtn: View = container.findViewById(R.id.fridayBtn)
        val saturdayBtn: View = container.findViewById(R.id.saturdayBtn)
        val sundayBtn: View = container.findViewById(R.id.sundayBtn)

        weekdaySelectorBtns = WeekdaySelectorBtns(
            mondayBtn,
            tuesdayBtn,
            wednesdayBtn,
            thursdayBtn,
            fridayBtn,
            saturdayBtn,
            sundayBtn
        ) {
            viewModel.select(it)
        }
    }
}

class TodoListAdapter(
    private val onAdd: (String) -> Unit,
    private val onToggleComplete: (TodoEntity) -> Unit,
    private val onDelete: (TodoEntity) -> Unit
) : RecyclerView.Adapter<TodoListAdapter.TodoViewHolder>() {

    private var data: ArrayList<TodoEntity> = arrayListOf()

    sealed class TodoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        class New(itemView: View, onAdd: (String) -> Unit) : TodoViewHolder(itemView) {
            private val editText: EditText

            init {
                editText = itemView.findViewById(R.id.editText)

                editText.onDone {
                    // TODO: HINT: todo add method starts from here
                    onAdd(editText.text.toString())
                    editText.setText("")
                }
            }
        }

        class Existing(
            itemView: View,
            private val onToggleComplete: (TodoEntity) -> Unit,
            private val onDelete: (TodoEntity) -> Unit
        ) : TodoViewHolder(itemView) {
            private val title: TextView = itemView.findViewById(R.id.title)
            private val checkIc: ImageView = itemView.findViewById(R.id.checkIc)
            private val deleteBtn: View = itemView.findViewById(R.id.deleteBtn)

            fun bind(todo: TodoEntity) {
                title.text = todo.title
                checkIc.setImageResource(if (todo.completed) R.drawable.check_on else R.drawable.check_off)

                if (todo.completed) {
                    title.paintFlags = title.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
                } else {
                    title.paintFlags = title.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
                }

                deleteBtn.setOnClickListener {
                    onDelete(todo)
                }

                checkIc.setOnClickListener {
                    onToggleComplete(todo)
                }
            }
        }
    }

    enum class TodoListItemType(val value: Int) {
        NEW(0), EXISTING(1);

        companion object {
            fun fromValue(value: Int): TodoListItemType {
                return entries.first { it.value == value }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TodoViewHolder {
        return when (TodoListItemType.fromValue(viewType)) {
            TodoListItemType.NEW -> {
                val itemView = LayoutInflater.from(parent.context)
                    .inflate(R.layout.list_item_todo_new, parent, false)
                TodoViewHolder.New(itemView) {
                    onAdd(it)
                }
            }

            TodoListItemType.EXISTING -> {
                val itemView = LayoutInflater.from(parent.context)
                    .inflate(R.layout.list_item_todo_entry, parent, false)
                TodoViewHolder.Existing(
                    itemView,
                    onToggleComplete = {
                        onToggleComplete(it)
                    },
                    onDelete = {
                        onDelete(it)
                    }
                )
            }
        }
    }

    override fun getItemCount(): Int {
        return data.size + 1
    }

    override fun onBindViewHolder(holder: TodoViewHolder, position: Int) {
        when (holder) {
            is TodoViewHolder.New -> {
            }

            is TodoViewHolder.Existing -> {
                holder.bind(data[position])
            }
        }
    }

    override fun getItemViewType(position: Int): Int {
        return if (position < data.size) {
            TodoListItemType.EXISTING.value
        } else {
            TodoListItemType.NEW.value
        }
    }

    fun setData(data: List<TodoEntity>) {
        this.data.clear()
        this.data.addAll(data)
        notifyDataSetChanged()
    }
}