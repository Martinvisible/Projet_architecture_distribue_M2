package fr.univangers.mashup.tmdb;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class MovieInfoDto {

    private final String title;
    private final List<String> genre;
    private final URL poster_path;
    private final int year;
    private final List<CharacterDto> characters;

    public MovieInfoDto(String title, List<String> genre, URL poster_path, int year) {
        this.title = title;
        this.genre = genre;
        this.poster_path = poster_path;
        this.year = year;
        this.characters = new ArrayList<>();
    }

    public String getTitle() {
        return title;
    }

    public List<String> getGenre() {
        return genre;
    }

    public URL getPoster_path() {
        return poster_path;
    }

    public int getYear() {
        return year;
    }

    public List<CharacterDto> getCharacters() {
        return characters;
    }

    public void addCharacter(CharacterDto characterDto) {this.characters.add(characterDto);}
}