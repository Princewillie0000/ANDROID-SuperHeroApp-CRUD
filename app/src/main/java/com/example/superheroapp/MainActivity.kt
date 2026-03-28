package com.example.superheroapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.superheroapp.adapter.SuperheroAdapter
import com.example.superheroapp.db.FakeDB

class MainActivity : AppCompatActivity() {

    private lateinit var superheroListRecyclerView: RecyclerView
    private lateinit var addSuperheroButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        bindWidgets()
        setUpRecyclerView()
        wireUpEvents()

    }

    /**
     * onResume runs every time the user returns to this screen.
     *
     * We use this to refresh the RecyclerView because the data may have changed
     * (For example, when a superhero was added, edited, or deleted on another screen).
     *
     * Without this, the list would show outdated data.
     */
    override fun onResume() {
        super.onResume()
        setUpRecyclerView()
    }

    /**
     * Binds all widgets from the XML layout to Kotlin properties.
     */
    private fun bindWidgets() {
        superheroListRecyclerView = findViewById(R.id.superhero_list_recycler_view)
        addSuperheroButton = findViewById(R.id.add_superhero_button)
    }

    /**
     * Wires up all event listeners for this screen.
     */
    private fun wireUpEvents() {
        addSuperheroButton.setOnClickListener {
           processAddSuperheroClick()
        }
    }

    /**
     * Retrieves all superheroes and displays them in the RecyclerView.
     */
    private fun setUpRecyclerView() {
        val superheroes = FakeDB.getAllSuperheroes()
        val superheroAdapter = SuperheroAdapter(superheroes)
        superheroListRecyclerView.layoutManager = LinearLayoutManager(this)
        superheroListRecyclerView.adapter = superheroAdapter
    }

    /**
     * Function that handles navigating to the Add Superhero screen.
     */
    private fun processAddSuperheroClick() {
        val intent = Intent(this, AddEditSuperheroActivity::class.java)
        startActivity(intent)
    }
}