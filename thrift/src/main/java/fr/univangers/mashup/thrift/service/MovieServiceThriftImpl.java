package fr.univangers.mashup.thrift.service;

import fr.univangers.mashup.model.Movie;
import fr.univangers.mashup.model.MovieModel;
import fr.univangers.mashup.model.MovieModelFactory;
import fr.univangers.mashup.model.VisualisationInfo;
import fr.univangers.mashup.model.exceptions.InputValidationException;
import fr.univangers.mashup.model.exceptions.MovieNotFoundException;
import fr.univangers.mashup.thrift.MovieDto;
import fr.univangers.mashup.thrift.MovieService;
import fr.univangers.mashup.thrift.ServiceMovieNotFoundException;
import org.apache.thrift.TException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MovieServiceThriftImpl implements MovieService.Iface {

    /**
     *
     * @param movie l'objet à convertir
     * @return la conversion du movie en movieDto.
     */
    private MovieDto movieToMovieDto(Movie movie) {
        return  new MovieDto(movie.getTitle(),
                movie.getYear(),
                movie.getVisualisationInfo().getDate().toString(),
                (int) movie.getVisualisationInfo().getRating());
    }

    /**
     *
     * @param movieDto l'objet à convertir
     * @return la conversion du movieDto en movie.
     * @throws IllegalArgumentException si l'année est hors des limites d'un short
     */
    private Movie movieDtoToMovie(MovieDto movieDto) {
        if (movieDto.getYear() < Short.MIN_VALUE || movieDto.getYear() > Short.MAX_VALUE) {
            throw new IllegalArgumentException("Année invalide");
        }
        VisualisationInfo infos = new VisualisationInfo(LocalDate.parse(movieDto.getVisualisationDate()), movieDto.getPoints());
        return  new Movie(movieDto.getTitle(),
                (short) movieDto.getYear(),
                infos);
    }



    @Override
    public void addMovie(MovieDto movie) throws TException {
        MovieModel model = MovieModelFactory.getModel();
        Movie m = movieDtoToMovie(movie);
        try {
            model.addMovie(m.getTitle(), m.getYear(), m.getVisualisationInfo().getDate(), m.getVisualisationInfo().getRating());
        }
        catch (InputValidationException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public MovieDto findMovieByTitle(String title) throws ServiceMovieNotFoundException {
        MovieModel model = MovieModelFactory.getModel();
        try {
            Movie m = model.findMovieByTitle(title);
            return movieToMovieDto(m);
        }
        catch (MovieNotFoundException e) {
            throw new ServiceMovieNotFoundException(e.getMessage());
        }
    }

    /**
     * @throws IllegalArgumentException si l'année est hors des limites d'un short
     */
    @Override
    public List<MovieDto> findMoviesByYear(int year) throws TException {
        if (year < Short.MIN_VALUE || year > Short.MAX_VALUE) {
            throw new IllegalArgumentException("Année invalide");
        }
        MovieModel model = MovieModelFactory.getModel();
        List<Movie> movies = model.findMoviesByYear((short) year);
        List<MovieDto> movieDtos = new ArrayList<>();
        for (Movie movie: movies) {
            movieDtos.add(movieToMovieDto(movie));
        }
        return movieDtos;
    }
}
