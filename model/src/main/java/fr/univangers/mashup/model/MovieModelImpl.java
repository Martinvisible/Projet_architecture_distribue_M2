package fr.univangers.mashup.model;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import fr.univangers.mashup.model.exceptions.InputValidationException;
import fr.univangers.mashup.model.exceptions.MovieNotFoundException;
import com.fasterxml.jackson.core.type.TypeReference;
import fr.univangers.mashup.model.utils.ModelConstants;
import fr.univangers.mashup.model.utils.PropertyValidator;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;

/**
 * La liste des films est partagée entre toutes les requêtes du serveur :
 * ses accès sont synchronisés, et un film de la liste n'est jamais modifié mais remplacé.
 */
public class MovieModelImpl implements MovieModel{

    private static final List<Movie> listMovies;

    static{
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        try (InputStream inputStream =
                     MovieModelImpl.class.getResourceAsStream("/movies_100.json")) {

            if (inputStream == null) {
                throw new IllegalStateException("movies_100.json introuvable");
            }

            listMovies = mapper.readValue(
                    inputStream,
                    new TypeReference<List<Movie>>() {}
            );

        } catch (IOException e) {
            throw new RuntimeException("Impossible de lire les films", e);
        }

    }
    @Override
    public void addMovie(String title, short year, LocalDate visualisationDate, int score) throws InputValidationException {
        // vérification de la validité
        validateAddingMovie(title, year, visualisationDate, score);
        VisualisationInfo visualisationInfo = new VisualisationInfo(visualisationDate, score);
        synchronized (listMovies) {
            int index = indexOfTitle(title);
            if (index >= 0) {
                // si le film existe déjà on met à jour son contenu (le titre sert d'identifiant)
                String existingTitle = listMovies.get(index).getTitle();
                listMovies.set(index, new Movie(existingTitle, year, visualisationInfo));
            } else {
                // S'il n'existe pas on l'ajoute à la liste
                listMovies.add(new Movie(title, year, visualisationInfo));
            }
        }
    }

    @Override
    public Movie findMovieByTitle(String title) throws MovieNotFoundException {
        synchronized (listMovies) {
            int index = indexOfTitle(title);
            if (index >= 0) {
                return listMovies.get(index);
            }
        }
        throw new MovieNotFoundException(title);
    }

    /**
     * À appeler en détenant le verrou sur listMovies.
     * @return la position du film dans la liste, ou -1 s'il n'y est pas
     */
    private int indexOfTitle(String title) {
        for (int i = 0; i < listMovies.size(); i++) {
            if (listMovies.get(i).getTitle().equalsIgnoreCase(title)) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public List<Movie> findMoviesByYear(short year) {
        List<Movie> result = new ArrayList<>();
        synchronized (listMovies) {
            for (Movie movie : listMovies) {
                if (movie.getVisualisationInfo().getDate().getYear() == year) {
                    result.add(movie);
                }
            }
        }
        return result;
    }

    /**
     * Valide l'ajout d'un film.
     * Un film doit :
     * - avoir un titre
     * - avoir une date de sortie supếrieur ou égal au tout premier film et inférieur ou égale à l'année courante
     * - une date de visionnage supérieur ou égal à l'année de sortie et inférieur ou égale à l'année courante
     * - une note entière comprise entre 0 et 10
     * @param title
     * @param year
     * @param visualisationDate
     * @param score
     * @throws InputValidationException
     */
    private void validateAddingMovie(String title, short year, LocalDate visualisationDate, int score) throws InputValidationException
    {
        PropertyValidator.validateMandatoryString("Movie title", title);
        PropertyValidator.validateLong("Release date", year, ModelConstants.YEAR_OF_FIRST_MOVIE, Year.now().getValue());
        if (visualisationDate == null) {
            throw new InputValidationException("Review date cannot be null");
        }
        PropertyValidator.validateLong("Review date", visualisationDate.getYear(),year, Year.now().getValue());
        PropertyValidator.validateLong("Rating", score, ModelConstants.NOTE_MINIMUM, ModelConstants.NOTE_MAXIMUM);
    }
}
