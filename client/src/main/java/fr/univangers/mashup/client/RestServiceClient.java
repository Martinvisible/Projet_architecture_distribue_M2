package fr.univangers.mashup.client;

import com.fasterxml.jackson.databind.ObjectMapper;
import fr.univangers.mashup.virtual.service.dto.VirtualServiceMovieDTO;
import org.apache.hc.client5.http.fluent.Request;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class RestServiceClient {

    private final String baseUrl;
    private final ObjectMapper objectMapper;

    public RestServiceClient(String baseUrl) {
        this.baseUrl = baseUrl;
        this.objectMapper = new ObjectMapper();
    }

    private String executeGetRequest(String url) throws IOException {
        return Request.get(url)
                .connectTimeout(org.apache.hc.core5.util.Timeout.ofSeconds(5))
                .responseTimeout(org.apache.hc.core5.util.Timeout.ofSeconds(10))
                .execute()
                .handleResponse(response -> {
                    int statusCode = response.getCode();
                    if (statusCode == 404) {
                        throw new RuntimeException("Ressource non trouvée (404)");
                    } else if (statusCode >= 400) {
                        throw new RuntimeException("Erreur serveur HTTP : " + statusCode);
                    }
                    return new String(response.getEntity().getContent().readAllBytes(), StandardCharsets.UTF_8);
                });
    }
    public VirtualServiceMovieDTO getMovieInformation(String title) throws IOException {

        String encodedTitle = URLEncoder.encode(title, StandardCharsets.UTF_8);
        String url = baseUrl + "/virtual/movies?title=" + encodedTitle;

        String jsonResponse = executeGetRequest(url);
        return objectMapper.readValue(jsonResponse, VirtualServiceMovieDTO.class);
    }
}