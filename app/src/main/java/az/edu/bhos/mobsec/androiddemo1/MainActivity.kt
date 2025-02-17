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


class MainActivity : AppCompatActivity() {

    private lateinit var incrementBtn: Button
    private lateinit var counterText: TextView
    private lateinit var searchInput: EditText
    private lateinit var countryListView: ListView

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

        incrementBtn = findViewById(R.id.incrementBtn)
        counterText = findViewById(R.id.counterText)
        searchInput = findViewById(R.id.searchInput)
        countryListView = findViewById(R.id.countryList)

        incrementBtn.setOnClickListener {
            // TODO: throttle the click events (do not count clicks faster than 1 click per second)
            viewModel.incrementClickCounter()

            // TODO: observe value changes from view model in observable way
            counterText.text = "Clicks: ${viewModel.getClickCounter()}"
        }


        val adapter = ArrayAdapter<String>(this, android.R.layout.simple_list_item_1)
        countryListView.adapter = adapter

        searchInput.addTextChangedListener {
            // TODO: debounce the search input (do not search for countries faster than 1 search per second)
            val countries = viewModel.searchCountry(it.toString())

            // TODO: update the list view with the search results in an observable way
            adapter.clear()
            adapter.addAll(countries)
        }
    }
}