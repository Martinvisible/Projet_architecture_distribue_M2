package fr.univangers.mashup.tmdb;

import com.fasterxml.jackson.databind.JsonNode;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class TMDbClientImpl implements MovieInformationClient {

    private static final String BASE_URL = "https://api.themoviedb.org/3";
    private static final String IMAGE_BASE_URL = "https://image.tmdb.org/t/p/w500";

    /**
     * Chaque personnage coûte une requête à TMDb : on se limite aux premiers rôles.
     */
    private static final int MAX_CHARACTERS = 10;

    private final String apiKey;
    private final JsonFetcher jsonFetcher;

    public TMDbClientImpl(String apiKey) {
        this(apiKey, new HttpJsonFetcher());
    }

    public TMDbClientImpl(String apiKey, JsonFetcher jsonFetcher) {
        this.apiKey = apiKey;
        this.jsonFetcher = jsonFetcher;
    }

    @Override
    public MovieInfoDto findMovieInformation(String title) throws MovieInfoNotFoundException {
        return buildMovieInformation(searchMovies(title).get(0));
    }

    @Override
    public MovieInfoDto findMovieInformation(String title, int year) throws MovieInfoNotFoundException {
        JsonNode searchResults = searchMovies(title);
        for (JsonNode movie : searchResults) {
            if (releaseYear(movie) == year) {
                return buildMovieInformation(movie);
            }
        }
        return buildMovieInformation(searchResults.get(0));
    }

    /**
     * @return les résultats de la recherche (au moins un), du plus au moins pertinent
     */
    private JsonNode searchMovies(String title) throws MovieInfoNotFoundException {
        String encodedTitle = URLEncoder.encode(title, StandardCharsets.UTF_8);
        JsonNode searchResults = requestJson(
                BASE_URL + "/search/movie?api_key=" + apiKey + "&query=" + encodedTitle
        ).path("results");

        if (!searchResults.isArray() || searchResults.isEmpty()) {
            throw new MovieInfoNotFoundException("Pas de film trouvé : " + title);
        }

        return searchResults;
    }

    private int releaseYear(JsonNode movie) {
        String releaseDate = movie.path("release_date").asText();
        return releaseDate.length() >= 4
                ? Integer.parseInt(releaseDate.substring(0, 4))
                : 0;
    }

    private MovieInfoDto buildMovieInformation(JsonNode movie) {
        int movieId = movie.path("id").asInt();
        String movieTitle = movie.path("title").asText();
        int movieYear = releaseYear(movie);
        URL moviePosterUrl = toImageUrl(movie.path("poster_path").asText(null));

        JsonNode genreNodes = requestJson(
                BASE_URL + "/movie/" + movieId + "?api_key=" + apiKey
        ).path("genres");
        List<String> movieGenres = new ArrayList<>();
        if (genreNodes.isArray()) {
            for (JsonNode genre : genreNodes) {
                movieGenres.add(genre.path("name").asText());
            }
        }

        MovieInfoDto movieDto = new MovieInfoDto(
                movieTitle,
                movieGenres,
                moviePosterUrl,
                movieYear
        );

        JsonNode cast = requestJson(
                BASE_URL + "/movie/" + movieId + "/credits?api_key=" + apiKey
        ).path("cast");

        // TMDb renvoie le casting par ordre d'importance des rôles
        int characterCount = Math.min(cast.size(), MAX_CHARACTERS);
        for (int i = 0; i < characterCount; i++) {
            JsonNode castMember = cast.get(i);
            int personId = castMember.path("id").asInt();
            JsonNode person = requestJson(
                    BASE_URL + "/person/" + personId + "?api_key=" + apiKey
            );

            movieDto.addCharacter(new CharacterDto(
                    castMember.path("character").asText(),
                    toImageUrl(castMember.path("profile_path").asText(null)),
                    castMember.path("name").asText(),
                    person.path("birthday").asText(null),
                    person.path("place_of_birth").asText(null),
                    person.path("deathday").asText(null)
            ));
        }

        return movieDto;
    }

    private JsonNode requestJson(String url) {
        JsonNode root = jsonFetcher.fetch(url);

        if (root.has("status_code")) {
            throw new IllegalStateException(
                    "TMDb a refusé la requête : "
                            + root.path("status_message").asText()
            );
        }

        return root;
    }

    private URL toImageUrl(String imagePath) {
        if (imagePath == null || imagePath.isBlank()) {
            return null;
        }

        try {
            return URI.create(IMAGE_BASE_URL + imagePath).toURL();
        } catch (IllegalArgumentException | MalformedURLException e) {
            throw new IllegalStateException(
                    "URL d'image TMDb invalide : " + imagePath,
                    e
            );
        }
    }
}
