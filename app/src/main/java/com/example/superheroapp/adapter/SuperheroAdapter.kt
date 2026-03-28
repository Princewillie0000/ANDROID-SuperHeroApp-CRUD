package com.example.superheroapp.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.superheroapp.AddEditSuperheroActivity
import com.example.superheroapp.R
import com.example.superheroapp.SuperheroDetails
import com.example.superheroapp.db.FakeDB
import com.example.superheroapp.models.Superhero


class SuperheroAdapter(private val superheroes: MutableList<Superhero>) :
    RecyclerView.Adapter<SuperheroAdapter.ViewHolder>() {

    /**
     * ViewHolder holds references to all views in a single row.
     *
     * This prevents repeated calls to findViewById() and improves performance.
     */
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {

        val superheroImageImageView: ImageView
        val superheroNameTextView: TextView
        val realNameTextView: TextView
        val editSuperheroButton: Button
        val deleteSuperheroButton: Button

        init {
            // Define click listener for the ViewHolder's View
            superheroImageImageView = view.findViewById(R.id.superhero_image_image_view)
            superheroNameTextView = view.findViewById(R.id.superhero_name_text_view)
            realNameTextView = view.findViewById(R.id.real_name_text_view)
            editSuperheroButton = view.findViewById(R.id.edit_superhero_button)
            deleteSuperheroButton = view.findViewById(R.id.delete_superhero_button)
        }
    }

    /**
     * Called when your RecyclerView needs to create a NEW row.
     *
     * "Inflate" means converting the XML layout into a real View object
     * that can be displayed on the screen.
     */
    override fun onCreateViewHolder(viewGroup: ViewGroup, viewType: Int): ViewHolder {
        // Create a new view, which defines the UI of the list item
        val view = LayoutInflater.from(viewGroup.context)
            .inflate(R.layout.row_superhero, viewGroup, false)

        return ViewHolder(view)
    }

    /**
     * Called when RecyclerView needs to DISPLAY data in a row.
     *
     * This is where we:
     * 1. Get the current superhero from the list
     * 2. Bind the data to the UI (TextViews, ImageView)
     * 3. Attach click events
     *
     * Inflate builds the row.
     * Bind fills the row with data.
     */
    override fun onBindViewHolder(viewHolder: ViewHolder, position: Int) {

        val currentSuperhero = superheroes[position]

        viewHolder.superheroNameTextView.text = currentSuperhero.superheroName
        viewHolder.realNameTextView.text = currentSuperhero.realName

        Glide.with(viewHolder.itemView.context)
            .load(currentSuperhero.superheroImageUrl)
            .placeholder(R.mipmap.ic_launcher)   // while loading
            .error(R.mipmap.ic_launcher)         // if URL fails
            .into(viewHolder.superheroImageImageView)

        // Get element from your dataset at this position and replace the
        // contents of the view with that element
        wireUpEvents(viewHolder,position)

    }

    /**
     * Returns the total number of superheroes in the list.
     */
    override fun getItemCount() = superheroes.size


    //Helper functions

    /**
     * Wires up all click events for a row.
     *
     * - Row click -> Go To Superhero Details Screen
     * - Edit button -> Go To edit screen
     * - Delete button -> Delete superhero
     */
    fun wireUpEvents(holder: ViewHolder, position: Int){

        val currentSuperhero = superheroes[position]

        holder.itemView.setOnClickListener {
            goToNextScreen(holder.itemView,SuperheroDetails::class.java,currentSuperhero)
        }

        holder.editSuperheroButton.setOnClickListener {
            goToNextScreen(holder.itemView,AddEditSuperheroActivity::class.java,currentSuperhero)
        }

        holder.deleteSuperheroButton.setOnClickListener {
            processDeleteClick(holder.itemView,position,currentSuperhero)
        }
    }

    /**
     * Navigates to another screen and passes the superhero id.
     * @param view The current view (used for context)
     * @param destinationActivity The activity to navigate to
     * @param superhero The selected superhero
     */
    private fun goToNextScreen(view: View, destinationActivity: Class<*>, superhero: Superhero) {
        val intent = Intent(view.context, destinationActivity)
        intent.putExtra("EXTRA_SUPERHERO_ID", superhero.id)
        view.context.startActivity(intent)
    }

    /**
     * Controller function that handles deleting a superhero.
     *
     * Removes the superhero from FakeDB and updates the RecyclerView.
     */
    private fun processDeleteClick(view: View, position: Int, superhero: Superhero) {

        FakeDB.deleteSuperhero(superhero.id)
        notifyItemRemoved(position)
        showMessage(view, "The superhero was deleted successfully")

    }

    /**
     * Displays a message to the user.
     */
    private fun showMessage(view:View,message:String){
        Toast.makeText(view.context,message, Toast.LENGTH_SHORT).show()
    }


}