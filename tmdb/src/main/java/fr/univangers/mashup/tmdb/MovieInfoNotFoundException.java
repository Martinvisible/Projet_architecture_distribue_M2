package fr.univangers.mashup.tmdb;

public class MovieInfoNotFoundException extends Exception{
    public MovieInfoNotFoundException(String message) {
        super(message);
    }
}