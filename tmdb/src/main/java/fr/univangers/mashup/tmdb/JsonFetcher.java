package fr.univangers.mashup.tmdb;

import com.fasterxml.jackson.databind.JsonNode;

public interface JsonFetcher {

    JsonNode fetch(String url);
}
