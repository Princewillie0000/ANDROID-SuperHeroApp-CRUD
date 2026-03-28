package com.example.superheroapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.superheroapp.db.FakeDB
import com.example.superheroapp.models.Superhero

class AddEditSuperheroActivity : AppCompatActivity() {

    private lateinit var formTitleTextView: TextView
    private lateinit var superheroNameEditText: EditText
    private lateinit var realNameEditText: EditText
    private lateinit var powerLevelEditText: EditText
    private lateinit var superheroImageUrlEditText: EditText
    private lateinit var descriptionEditText: EditText
    private lateinit var saveSuperheroButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_add_edit_superhero)

        bindWidgets()
        getIntentValue()
        populateFormIfEditing()
        wireUpEvents()

    }

    /**
     * Binds all widgets from the XML layout to Kotlin properties.
     */
    private fun bindWidgets() {
        formTitleTextView = findViewById(R.id.form_title_text_view)
        superheroNameEditText = findViewById(R.id.superhero_name_edit_text)
        realNameEditText = findViewById(R.id.real_name_edit_text)
        powerLevelEditText = findViewById(R.id.power_level_edit_text)
        superheroImageUrlEditText = findViewById(R.id.superhero_image_url_edit_text)
        descriptionEditText = findViewById(R.id.description_edit_text)
        saveSuperheroButton = findViewById(R.id.save_superhero_button)
    }

    /**
     * Retrieves the superhero id from the Intent, if one was passed.
     * If an id exists, the screen will behave in edit mode, if not
     * then it will be in add mode
     */
    private fun getIntentValue():Int? {
        val selectedSuperheroId = intent.getIntExtra("EXTRA_SUPERHERO_ID", -1)

        if(selectedSuperheroId == -1){
            return null
        }

        return selectedSuperheroId
    }

    /**
     * If the screen is in edit mode, populate the form fields
     * with the existing superhero data.
     */
    private fun populateFormIfEditing() {

        /*if getIntentValue() returns null then no superheroID was passed in
         the intent and thus */
        val selectedSuperheroId = getIntentValue()

        if (selectedSuperheroId == null) {
            formTitleTextView.text = "Add Superhero"
            return
        }

        formTitleTextView.text = "Edit Superhero"

        val superhero = FakeDB.getASuperhero(selectedSuperheroId)

        if (superhero == null) {
            displayMessage("Superhero not found.")
            return
        }

        superheroNameEditText.setText(superhero.superheroName)
        realNameEditText.setText(superhero.realName)
        powerLevelEditText.setText(superhero.powerLevel.toString())
        superheroImageUrlEditText.setText(superhero.superheroImageUrl)
        descriptionEditText.setText(superhero.description)
    }


    /**
     * Wires up all event listeners for this screen.
     */
    private fun wireUpEvents() {
        saveSuperheroButton.setOnClickListener {
            processSaveSuperhero()
        }
    }

    /**
     * Displays a message to the user.
     *
     * @param message The message to display.
     */
    private fun displayMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    /**
     * Controller function that handles saving a superhero.
     * It determines whether the user is adding a new superhero or editing an existing one.
     */
    private fun processSaveSuperhero() {
        val superhero = getValidatedInput()

        if(superhero == null){
            return
        }

        val selectedSuperheroId = getIntentValue()

        if (selectedSuperheroId != null) {
            FakeDB.editSuperhero(selectedSuperheroId, superhero)
            displayMessage("Superhero updated successfully.")
        } else {
            FakeDB.addSuperhero(superhero)
            displayMessage("Superhero added successfully.")
        }

        finish()
    }

    /**
     * Validates all user input fields and returns a Superhero object if valid
     * @return A Superhero object if all inputs are valid, otherwise null.
     */
    private fun getValidatedInput(): Superhero? {
        val superheroName = superheroNameEditText.text.toString().trim()
        val realName = realNameEditText.text.toString().trim()
        val powerLevelText = powerLevelEditText.text.toString().trim()
        val superheroImageUrl = superheroImageUrlEditText.text.toString().trim()
        val description = descriptionEditText.text.toString().trim()

        if (superheroName.isEmpty()) {
            displayMessage("Superhero name is required.")
            return null
        }

        if (realName.isEmpty()) {
            displayMessage("Real name is required.")
            return null
        }

        if (powerLevelText.isEmpty()) {
            displayMessage("Power level is required.")
            return null
        }

        val powerLevel = powerLevelText.toIntOrNull()
        if (powerLevel == null) {
            displayMessage("Power level must be a valid number.")
            return null
        }

        if (superheroImageUrl.isEmpty()) {
            displayMessage("Superhero image URL is required.")
            return null
        }

        if (description.isEmpty()) {
            displayMessage("Description is required.")
            return null
        }

        /**
         * If no superhero id was passed (Add mode), default to 0.
         * The FakeDB will generate the actual id when adding a new superhero.
         */
        var selectedSuperheroId = getIntentValue()

        if(selectedSuperheroId == null){
            selectedSuperheroId = 0
        }

        return Superhero(
            id = selectedSuperheroId,
            realName = realName,
            superheroName = superheroName,
            powerLevel = powerLevel,
            superheroImageUrl = superheroImageUrl,
            description = description
        )
    }


}