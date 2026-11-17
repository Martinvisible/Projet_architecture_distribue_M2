package fr.univangers.mashup.tmdb;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.hc.client5.http.fluent.Request;

import java.io.IOException;

final class HttpJsonFetcher implements JsonFetcher {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public JsonNode fetch(String url) {
        try {
            String response = Request.get(url).execute().returnContent().asString();
            return objectMapper.readTree(response);
        } catch (IOException e) {
            throw new IllegalStateException(
                    "Impossible de joindre TMDb ou de lire sa réponse",
                    e
            );
        }
    }
}
