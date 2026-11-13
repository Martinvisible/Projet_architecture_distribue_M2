package fr.univangers.mashup.tmdb;

import java.net.URL;

public class CharacterDto {

    private final String characterName;
    private final URL imgUrl;
    private final String actorName;
    private final String birthday;
    private final String placeOfBirth;
    private String deathday;

    public CharacterDto(String placeOfBirth, String birthday, String actorName, URL imgUrl, String characterName) {
        this.placeOfBirth = placeOfBirth;
        this.birthday = birthday;
        this.actorName = actorName;
        this.imgUrl = imgUrl;
        this.characterName = characterName;
    }

    public CharacterDto(String characterName, URL imgUrl, String actorName, String birthday, String placeOfBirth, String deathday) {
        this.characterName = characterName;
        this.imgUrl = imgUrl;
        this.actorName = actorName;
        this.birthday = birthday;
        this.placeOfBirth = placeOfBirth;
        this.deathday = deathday;
    }

    public String getCharacterName() {
        return characterName;
    }

    public URL getImgUrl() {
        return imgUrl;
    }

    public String getActorName() {
        return actorName;
    }

    public String getBirthday() {
        return birthday;
    }

    public String getPlaceOfBirth() {
        return placeOfBirth;
    }

    public String getDeathday() {
        return deathday;
    }
}