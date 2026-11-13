package fr.univangers.mashup.virtual.service.dto;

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
    private final int points;

    public VirtualServiceMovieDTO(String title, int year, List<String> genres, String posterUrl,
                                  List<VirtualCharacterDTO> characters, String visualisationDate, int points) {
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

    public int getPoints() {
        return points;
    }
}
