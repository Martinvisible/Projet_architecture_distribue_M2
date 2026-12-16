namespace java fr.univangers.mashup.thrift

typedef i32 int

exception ServiceMovieNotFoundException  {
    1: string message
}

exception ServiceInputValidationException {
    1: string message
}

struct MovieDto {
    1: string title
    2: int year
    3: string visualisationDate
    4: int points
}

service MovieService
{

    /**
    * Ajoute un film au modèle
    *
    * @param movieDto le film à ajouter
    * @throws ServiceInputValidationException si les informations du film sont invalides
    */
    void addMovie(
        1: MovieDto movie
    ) throws (1: ServiceInputValidationException error)

    /**
    * Cherche un film dans le modèle d'après son titre
    *
    * @param title le titre du film recherché
    * @return le film trouvé
    * @throws ServiceMovieNotFoundException si le film n'a pas été trouvé
    */
    MovieDto findMovieByTitle(
        1: string title
    ) throws (1: ServiceMovieNotFoundException error)

    /**
    * Cherche la liste des films du modèle vus pendant une année
    *
    * @param year l'année de visionnage des films recherchés
    * @return la liste des films trouvés
    */
    list<MovieDto> findMoviesByYear(
        1: int year
    )
}
