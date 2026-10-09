package fr.univangers.mashup.model;

import fr.univangers.mashup.model.exceptions.InputValidationException;
import fr.univangers.mashup.model.exceptions.MovieNotFoundException;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MovieModelImplTest {

    private final MovieModel model = MovieModelFactory.getModel();

    @Test
    void loadsMoviesFromJson() throws MovieNotFoundException {
        Movie movie = model.findMovieByTitle("The Shawshank Redemption");

        assertEquals((short) 1994, movie.getYear());
        assertNotNull(movie.getVisualisationInfo());
        assertEquals(
                LocalDate.of(2025, 1, 3),
                movie.getVisualisationInfo().getDate()
        );
    }

    @Test
    void findsMoviesByYear() {
        List<Movie> movies = model.findMoviesByYear((short) 1994);

        assertTrue(movies.stream()
                .anyMatch(movie -> "The Shawshank Redemption"
                        .equals(movie.getTitle())));
    }

    @Test
    void throwsWhenMovieDoesNotExist() {
        assertThrows(
                MovieNotFoundException.class,
                () -> model.findMovieByTitle("Movie that does not exist")
        );
    }

    @Test
    void addsANewMovie() throws Exception {
        String title = uniqueTitle();

        model.addMovie(
                title,
                (short) 2020,
                LocalDate.of(2021, 2, 3),
                8.5
        );

        Movie movie = model.findMovieByTitle(title);
        assertEquals((short) 2020, movie.getYear());
        assertEquals(8.5, movie.getVisualisationInfo().getRating());
    }

    @Test
    void updatesExistingMovieWithoutAddingADuplicate() throws Exception {
        String title = uniqueTitle();

        model.addMovie(title, (short) 2020,
                LocalDate.of(2021, 2, 3), 8.5);
        model.addMovie(title, (short) 2020,
                LocalDate.of(2022, 4, 5), 9.0);

        List<Movie> movies = model.findMoviesByYear((short) 2020).stream()
                .filter(movie -> title.equals(movie.getTitle()))
                .toList();

        assertEquals(1, movies.size());
        assertEquals(
                LocalDate.of(2022, 4, 5),
                movies.get(0).getVisualisationInfo().getDate()
        );
        assertEquals(9.0, movies.get(0).getVisualisationInfo().getRating());
    }

    @Test
    void rejectsNullAndBlankTitles() {
        assertThrows(
                InputValidationException.class,
                () -> model.addMovie(
                        null, (short) 2020,
                        LocalDate.of(2021, 1, 1), 5
                )
        );
        assertThrows(
                InputValidationException.class,
                () -> model.addMovie(
                        "   ", (short) 2020,
                        LocalDate.of(2021, 1, 1), 5
                )
        );
    }

    @Test
    void rejectsInvalidYears() {
        assertThrows(
                InputValidationException.class,
                () -> model.addMovie(
                        uniqueTitle(), (short) 1849,
                        LocalDate.of(1850, 1, 1), 5
                )
        );
        assertThrows(
                InputValidationException.class,
                () -> model.addMovie(
                        uniqueTitle(),
                        (short) (LocalDate.now().getYear() + 1),
                        LocalDate.now(),
                        5
                )
        );
    }

    @Test
    void rejectsInvalidVisualisationDates() {
        assertThrows(
                InputValidationException.class,
                () -> model.addMovie(
                        uniqueTitle(), (short) 2020, null, 5
                )
        );
        assertThrows(
                InputValidationException.class,
                () -> model.addMovie(
                        uniqueTitle(), (short) 2020,
                        LocalDate.of(2019, 12, 31), 5
                )
        );
    }

    @Test
    void rejectsInvalidRatings() {
        assertThrows(
                InputValidationException.class,
                () -> model.addMovie(
                        uniqueTitle(), (short) 2020,
                        LocalDate.of(2020, 1, 1), -0.1
                )
        );
        assertThrows(
                InputValidationException.class,
                () -> model.addMovie(
                        uniqueTitle(), (short) 2020,
                        LocalDate.of(2020, 1, 1), 10.1
                )
        );
        assertThrows(
                InputValidationException.class,
                () -> model.addMovie(
                        uniqueTitle(), (short) 2020,
                        LocalDate.of(2020, 1, 1), Double.NaN
                )
        );
    }

    private static String uniqueTitle() {
        return "JUnit movie " + UUID.randomUUID();
    }
}
