import com.fasterxml.jackson.databind.JsonNode;

interface JsonFetcher {

    JsonNode fetch(String url);
}
