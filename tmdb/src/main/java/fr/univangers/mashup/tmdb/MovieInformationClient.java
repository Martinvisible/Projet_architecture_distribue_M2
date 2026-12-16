package fr.univangers.mashup.tmdb;

public interface MovieInformationClient {

    /**
     * Cherche un film d'après son titre : le premier résultat est retenu.
     */
    MovieInfoDto findMovieInformation(String title)
        throws MovieInfoNotFoundException;

    /**
     * Cherche un film d'après son titre et son année de sortie, pour distinguer les films homonymes.
     * Si aucun résultat n'est sorti cette année-là, le premier est retenu.
     */
    MovieInfoDto findMovieInformation(String title, int year)
        throws MovieInfoNotFoundException;
}
