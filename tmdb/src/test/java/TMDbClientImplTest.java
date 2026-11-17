import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import fr.univangers.mashup.tmdb.*;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TMDbClientImplTest {

    private static final String API_KEY = "test-key";
    private static final String BASE_URL = "https://api.themoviedb.org/3";

    @Test
    void findsMovieAndBuildsItsCharacters() throws Exception {
        FakeJsonFetcher fetcher = new FakeJsonFetcher();
        fetcher.add(
                BASE_URL + "/search/movie?api_key=" + API_KEY + "&query=Test+Movie",
                """
                {"results":[
                  {"id":42,"title":"Test Movie","release_date":"2020-02-03","poster_path":"/poster.jpg"}
                ]}
                """
        );
        fetcher.add(
                BASE_URL + "/movie/42?api_key=" + API_KEY,
                """
                {"genres":[{"id":18,"name":"Drama"},{"id":9648,"name":"Mystery"}]}
                """
        );
        fetcher.add(
                BASE_URL + "/movie/42/credits?api_key=" + API_KEY,
                """
                {"cast":[
                  {"id":7,"character":"Detective","name":"Jane Doe","profile_path":"/jane.jpg"}
                ]}
                """
        );
        fetcher.add(
                BASE_URL + "/person/7?api_key=" + API_KEY,
                """
                {"birthday":"1980-01-01","deathday":null,"place_of_birth":"Paris"}
                """
        );

        MovieInfoDto movie = new TMDbClientImpl(API_KEY, fetcher)
                .findMovieInformation("Test Movie");

        assertEquals("Test Movie", movie.getTitle());
        assertEquals(2020, movie.getYear());
        assertEquals(java.util.List.of("Drama", "Mystery"), movie.getGenre());
        assertEquals(
                "https://image.tmdb.org/t/p/w500/poster.jpg",
                movie.getPoster_path().toString()
        );
        assertEquals(1, movie.getCharacters().size());

        CharacterDto character = movie.getCharacters().get(0);
        assertEquals("Detective", character.getCharacterName());
        assertEquals("Jane Doe", character.getActorName());
        assertEquals("1980-01-01", character.getBirthday());
        assertEquals("Paris", character.getPlaceOfBirth());
        assertNull(character.getDeathday());
        assertEquals(
                "https://image.tmdb.org/t/p/w500/jane.jpg",
                character.getImgUrl().toString()
        );
    }

    @Test
    void throwsWhenTheSearchReturnsNoMovie() throws Exception {
        FakeJsonFetcher fetcher = new FakeJsonFetcher();
        fetcher.add(
                BASE_URL + "/search/movie?api_key=" + API_KEY + "&query=Never+Found",
                "{\"results\":[]}"
        );

        MovieInfoNotFoundException exception = assertThrows(
                MovieInfoNotFoundException.class,
                () -> new TMDbClientImpl(API_KEY, fetcher)
                        .findMovieInformation("Never Found")
        );

        assertEquals("Pas de film trouvé : Never Found", exception.getMessage());
    }

    @Test
    void acceptsMissingOptionalImageAndPersonFields() throws Exception {
        FakeJsonFetcher fetcher = new FakeJsonFetcher();
        fetcher.add(
                BASE_URL + "/search/movie?api_key=" + API_KEY + "&query=Unknown+Fields",
                """
                {"results":[
                  {"id":3,"title":"Unknown Fields","release_date":"","poster_path":null}
                ]}
                """
        );
        fetcher.add(
                BASE_URL + "/movie/3?api_key=" + API_KEY,
                "{\"genres\":[]}"
        );
        fetcher.add(
                BASE_URL + "/movie/3/credits?api_key=" + API_KEY,
                """
                {"cast":[
                  {"id":4,"character":"Someone","name":"An Actor","profile_path":null}
                ]}
                """
        );
        fetcher.add(
                BASE_URL + "/person/4?api_key=" + API_KEY,
                "{}"
        );

        MovieInfoDto movie = new TMDbClientImpl(API_KEY, fetcher)
                .findMovieInformation("Unknown Fields");

        assertEquals(0, movie.getYear());
        assertNull(movie.getPoster_path());
        assertEquals(1, movie.getCharacters().size());
        assertNull(movie.getCharacters().get(0).getImgUrl());
        assertNull(movie.getCharacters().get(0).getBirthday());
        assertNull(movie.getCharacters().get(0).getPlaceOfBirth());
        assertNull(movie.getCharacters().get(0).getDeathday());
    }

    @Test
    void reportsErrorsReturnedByTmdb() throws Exception {
        FakeJsonFetcher fetcher = new FakeJsonFetcher();
        fetcher.add(
                BASE_URL + "/search/movie?api_key=" + API_KEY + "&query=Any+Title",
                """
                {"status_code":7,"status_message":"Invalid API key"}
                """
        );

        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> new TMDbClientImpl(API_KEY, fetcher)
                        .findMovieInformation("Any Title")
        );

        assertEquals(
                "TMDb a refusé la requête : Invalid API key",
                exception.getMessage()
        );
    }

    private static final class FakeJsonFetcher implements JsonFetcher {

        private final ObjectMapper objectMapper = new ObjectMapper();
        private final Map<String, JsonNode> responses = new HashMap<>();

        private void add(String url, String json) throws Exception {
            responses.put(url, objectMapper.readTree(json));
        }

        @Override
        public JsonNode fetch(String url) {
            JsonNode response = responses.get(url);
            if (response == null) {
                throw new AssertionError("URL inattendue : " + url);
            }
            return response;
        }
    }
}
