namespace java org.example.thrift


typedef i32 int

exception ServiceMovieNotFoundException  {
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
    void addMovie(
        1: MovieDto movie
    )

    MovieDto findMovieByTitle(
        1: string title
    ) throws (1: ServiceMovieNotFoundException error)

    list<MovieDto> findMoviesByYear(
        1: int year
    )
}
