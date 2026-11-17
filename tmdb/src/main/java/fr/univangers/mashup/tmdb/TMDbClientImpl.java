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
        String encodedTitle = URLEncoder.encode(title, StandardCharsets.UTF_8);
        JsonNode searchResults = requestJson(
                BASE_URL + "/search/movie?api_key=" + apiKey + "&query=" + encodedTitle
        ).path("results");

        if (!searchResults.isArray() || searchResults.isEmpty()) {
            throw new MovieInfoNotFoundException("Pas de film trouvé : " + title);
        }

        JsonNode firstMovie = searchResults.get(0);
        int movieId = firstMovie.path("id").asInt();
        String movieTitle = firstMovie.path("title").asText();
        String releaseDate = firstMovie.path("release_date").asText();
        int movieYear = releaseDate.length() >= 4
                ? Integer.parseInt(releaseDate.substring(0, 4))
                : 0;
        URL moviePosterUrl = toImageUrl(firstMovie.path("poster_path").asText(null));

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

        for (JsonNode castMember : cast) {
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
