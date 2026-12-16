package fr.univangers.mashup.model;

import fr.univangers.mashup.model.exceptions.InputValidationException;
import fr.univangers.mashup.model.exceptions.MovieNotFoundException;

import java.time.LocalDate;
import java.util.List;

public interface MovieModel {
    /**
     * Ajoute un film (ou met un jour un film déjà ajouté) dans le model
     * @param title titre du film
     * @param year année de sortie du film
     * @param visualisationDate date quand le film a été regardé
     * @param score note /10 du film par l'utilsateur
     */
    void addMovie(String title, short year, LocalDate visualisationDate, int score) throws InputValidationException;

    /**
     * Permet de retrouver un film avec son titre (sans tenir compte de la casse)
     * @param title
     * @return
     * @throws MovieNotFoundException si le film n'est pas trouvé
     */
    Movie findMovieByTitle(String title) throws MovieNotFoundException;

    /**
     * Renvoie une list<fr.univangers.mashup.model.Movie> de tous les films du model vus pendant l'année choisie
     * @param year année de visionnage
     * @return
     */
    List<Movie> findMoviesByYear(short year);
}
