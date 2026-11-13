package fr.univangers.mashup.tmdb;

import io.github.cdimascio.dotenv.Dotenv;

public class MovieInformationClientFactory {

    private static MovieInformationClient client;

    private MovieInformationClientFactory() {}

    public static MovieInformationClient getClient() {
        if (client == null) {
            Dotenv dotenv = Dotenv.load();
            String apiKey = dotenv.get("TMDB_API_KEY");

            if (apiKey == null || apiKey.isBlank())
                throw new IllegalStateException("Invalid API KEY");
            client = new TMDbClientImpl(apiKey);
        }

        return client;
    }
}
