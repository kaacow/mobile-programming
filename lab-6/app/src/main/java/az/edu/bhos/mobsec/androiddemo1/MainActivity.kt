package az.edu.bhos.mobsec.androiddemo1

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.addTextChangedListener
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.launch


class MainActivity : AppCompatActivity() {

    private lateinit var increaseButton: Button
    private lateinit var clickCountText: TextView
    private lateinit var searchBox: EditText
    private lateinit var listView: ListView

    private val viewModel = MainViewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        increaseButton = findViewById(R.id.incrementBtn)
        clickCountText = findViewById(R.id.counterText)
        searchBox = findViewById(R.id.searchInput)
        listView = findViewById(R.id.countryList)

        increaseButton.setOnClickListener {
            viewModel.increaseCounter()
        }

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.counterFlow.collect {
                    clickCountText.text = "Clicks: $it"
                }
            }
        }

        val adapter = ArrayAdapter<String>(this, android.R.layout.simple_list_item_1)
        listView.adapter = adapter

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.filteredResults.collect {
                    adapter.clear()
                    adapter.addAll(it)
                }
            }
        }

        searchBox.addTextChangedListener {
            viewModel.filterCountries(it.toString())
        }
    }
}