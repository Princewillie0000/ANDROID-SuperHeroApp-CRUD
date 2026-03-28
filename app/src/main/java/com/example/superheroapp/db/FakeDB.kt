package com.example.superheroapp.db

import com.example.superheroapp.models.Superhero

/**
 * FakeDB acts as an in-memory singleton database for the app.
 *
 * Its job is to store and manage the superhero list while the app is running.
 */
object FakeDB {

    private val superheroes:MutableList<Superhero> = mutableListOf(
        Superhero(
            id = 1,
            realName = "Clark Kent",
            superheroName = "Superman",
            powerLevel = 7,
            superheroImageUrl ="https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcT8fJnd59uvqZUBDuaGiopNPG0vXSC83UALtA&s",
            description = "Superman was born Kal-El, on the planet called Krypton. As a baby, his parents Jor-El and Lara sent him to Earth in a small spaceship shortly before Krypton was destroyed. "
        ),
        Superhero(
            id =2,
            realName = "Bruce Wayne",
            superheroName = "Batman",
            powerLevel = 10,
            superheroImageUrl ="https://media.cnn.com/api/v1/images/stellar/prod/211227135008-02-the-batman-trailer.jpg?q=h_1406,w_2500,x_0,y_0",
            description = "Batman Bruce Wayne, a wealthy American playboy, philanthropist, who resides in Gotham City."
        ),
        Superhero(
            id = 3,
            realName = "Diana Prince",
            superheroName = "Wonder Woman",
            powerLevel = 9,
            superheroImageUrl = "https://media.newyorker.com/photos/593581e785bd115baccba6d2/master/pass/Lane-Ten-Things-about-Wonder-Woman.jpg",
            description = "Wonder Woman is a legendary superheroine, Princess Diana of Themyscira, known as an Amazonian warrior with superhuman strength, flight, and the Lasso of Truth"
        ),
        Superhero(
            id = 4,
            realName = "Peter Parker",
            superheroName = "Spider man",
            powerLevel = 2,
            superheroImageUrl = "https://m.media-amazon.com/images/M/MV5BZWM0OWVmNTEtNWVkOS00MzgyLTkyMzgtMmE2ZTZiNjY4MmFiXkEyXkFqcGc@._V1_FMjpg_UX1000_.jpg",
            description = "Very strong"
        )
    )

    /**
     * Next ID starts AFTER the last existing item.
     */
    private var nextId: Int = superheroes.size + 1


    /**
     * Returns all superheroes in the fake database.
     *
     * @return A mutable list of all superheroes.
     */
    fun getAllSuperheroes(): MutableList<Superhero> {
        return superheroes
    }

    /**
     * Returns a single superhero by id.
     *
     * @param id The id of the superhero to retrieve.
     * @return The superhero if found, otherwise null.
     */
    fun getASuperhero(id: Int): Superhero? {
        return superheroes.find { superhero ->  superhero.id == id }
    }

    /**
     * Adds a new superhero.
     * Automatically generates a unique ID.
     */
    fun addSuperhero(newSuperhero: Superhero) {

        val superheroWithId = newSuperhero.copy(
            id = nextId
        )

        superheroes.add(superheroWithId)

        nextId++
    }


    /**
     * Deletes a superhero from the fake database by id.
     *
     * @param id The id of the superhero to delete.
     */
    fun deleteSuperhero(id: Int) {
        superheroes.removeAll { superhero ->
            superhero.id == id
        }
    }

    /**
     * Updates an existing superhero in the fake database.
     *
     * @param id The id of the superhero to edit.
     * @param updatedSuperhero The updated superhero object.
     */
    fun editSuperhero(id: Int, updatedSuperhero: Superhero) {
        for (i in superheroes.indices) {
            if (superheroes[i].id == id) {
                superheroes[i] = updatedSuperhero
                break
            }
        }
    }

}