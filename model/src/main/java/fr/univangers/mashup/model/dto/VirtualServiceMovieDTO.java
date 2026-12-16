package fr.univangers.mashup.model.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Contient les infos du film requêté (fusion des infos TMDB et Thrift)
 */
public class VirtualServiceMovieDTO {

    private final String title;
    private final int year;
    private final List<String> genres;
    private final String posterUrl;
    private final List<VirtualCharacterDTO> characters;
    private final String visualisationDate;
    private final double points;

    @JsonCreator
    public VirtualServiceMovieDTO(
            @JsonProperty("title") String title,
            @JsonProperty("year") int year,
            @JsonProperty("genres") List<String> genres,
            @JsonProperty("posterUrl") String posterUrl,
            @JsonProperty("characters") List<VirtualCharacterDTO> characters,
            @JsonProperty("visualisationDate") String visualisationDate,
            @JsonProperty("points") double points) {
        this.title = title;
        this.year = year;
        this.genres = genres;
        this.posterUrl = posterUrl;
        this.characters = characters;
        this.visualisationDate = visualisationDate;
        this.points = points;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    public List<String> getGenres() {
        return genres;
    }

    public String getPosterUrl() {
        return posterUrl;
    }

    public List<VirtualCharacterDTO> getCharacters() {
        return characters;
    }

    public String getVisualisationDate() {
        return visualisationDate;
    }

    public double getPoints() {
        return points;
    }
}
