package fr.univangers.mashup.model.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class VirtualCharacterDTO {

    private final String characterName;
    private final String actorName;
    private final String pictureUrl;
    private final String birthday;
    private final String deathday;
    private final String placeOfBirth;

    @JsonCreator
    public VirtualCharacterDTO(
            @JsonProperty("characterName") String characterName,
            @JsonProperty("actorName") String actorName,
            @JsonProperty("pictureUrl") String pictureUrl,
            @JsonProperty("birthday") String birthday,
            @JsonProperty("deathday") String deathday,
            @JsonProperty("placeOfBirth") String placeOfBirth
    ) {
        this.characterName = characterName;
        this.actorName = actorName;
        this.pictureUrl = pictureUrl;
        this.birthday = birthday;
        this.deathday = deathday;
        this.placeOfBirth = placeOfBirth;
    }

    public String getCharacterName() {
        return characterName;
    }

    public String getActorName() {
        return actorName;
    }

    public String getPictureUrl() {
        return pictureUrl;
    }

    public String getBirthday() {
        return birthday;
    }

    public String getDeathday() {
        return deathday;
    }

    public String getPlaceOfBirth() {
        return placeOfBirth;
    }
}
