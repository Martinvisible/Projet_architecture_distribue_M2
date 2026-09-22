package fr.univangers.mashup.model;

import fr.univangers.mashup.model.exceptions.MovieNotFoundException;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class MovieModelImpl implements MovieModel{

    private static List<Movie> listMovies;

    static{
        // TODO mma -> import depuis le fichier movies_100.json
        listMovies = new ArrayList<Movie>();
        Movie m = new Movie("The Dark Knight",(short) 2008,new VisualisationInfo(new Date(2008), 8.5));

        listMovies.add(m);

    }
    @Override
    public void addMovie(String title, short year, Date visualisationDate, double score) {
        // TODO mma
    }

    @Override
    public Movie findMovieByTitle(String title) throws MovieNotFoundException {
        // TODO mma
        return null;
    }

    @Override
    public List<Movie> findMoviesByYear(short year) {
        // TODO mma
        return null;
    }
}
