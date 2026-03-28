package com.example.superheroapp

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.superheroapp.db.FakeDB

class SuperheroDetails : AppCompatActivity() {

    private lateinit var superheroImageImageView: ImageView
    private lateinit var superheroNameTextView: TextView
    private lateinit var realNameTextView: TextView
    private lateinit var powerLevelTextView: TextView
    private lateinit var descriptionTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_superhero_details)

        bindWidgets()
        getIntentValue()
        displaySuperheroDetails()

    }

    /**
     * Binds all widgets from the XML layout to Kotlin properties.
     */
    private fun bindWidgets() {
        superheroImageImageView = findViewById(R.id.superhero_image_image_view)
        superheroNameTextView = findViewById(R.id.superhero_name_text_view)
        realNameTextView = findViewById(R.id.real_name_text_view)
        powerLevelTextView = findViewById(R.id.power_level_text_view)
        descriptionTextView = findViewById(R.id.description_text_view)
    }

    /**
     * Retrieves the superhero id passed from the previous screen.
     *
     * @return The superhero id if present, otherwise null.
     *
     * We return null when:
     * - No intent extra was passed
     * - The default value (-1) is detected
     */
    private fun getIntentValue():Int? {

        val selectedSuperheroId = intent.getIntExtra("EXTRA_SUPERHERO_ID", -1)

        if(selectedSuperheroId == -1){
            return null
        }

        return selectedSuperheroId
    }

    /**
     * Retrieves the selected superhero using the id from the Intent
     * and displays all of its details on the screen.
     *
     * Flow:
     * 1. Get id from Intent
     * 2. Validate id
     * 3. Retrieve superhero from FakeDB
     * 4. Populate UI
     */
    private fun displaySuperheroDetails() {

        val selectedSuperheroId = getIntentValue()

        if (selectedSuperheroId == null) {
            displayMessage("No Intent was passed ")
            finish()
            return
        }

        val superhero = FakeDB.getASuperhero(selectedSuperheroId)

        if (superhero == null) {
            displayMessage("Superhero not found.")
            finish()
            return
        }

        superheroNameTextView.text = superhero.superheroName
        realNameTextView.text = superhero.realName
        powerLevelTextView.text = superhero.powerLevel.toString()
        descriptionTextView.text = superhero.description

        /**
         * Remember, Glide is used to load images from a URL into an ImageView.
         *
         * Why we use Glide:
         * - Handles downloading images from the internet
         * - Manages caching and memory efficiently
         * - Prevents UI freezing (runs in background)
         */

        Glide.with(this)
            .load(superhero.superheroImageUrl)
            .placeholder(R.mipmap.ic_launcher)
            .error(R.mipmap.ic_launcher)
            .into(superheroImageImageView)
    }

    /**
     * Displays a short message to the user.
     *
     * @param message The message to display.
     */
    private fun displayMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

}