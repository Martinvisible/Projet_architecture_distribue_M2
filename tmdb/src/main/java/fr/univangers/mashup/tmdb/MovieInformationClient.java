package fr.univangers.mashup.tmdb;

public interface MovieInformationClient {

    MovieInfoDto findMovieInformation(String title)
        throws MovieInfoNotFoundException;
}
