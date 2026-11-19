package fr.univangers.mashup.virtual.service;

import fr.univangers.mashup.model.dto.VirtualCharacterDTO;
import fr.univangers.mashup.model.dto.VirtualServiceMovieDTO;
import fr.univangers.mashup.thrift.MovieDto;
import fr.univangers.mashup.tmdb.CharacterDto;
import fr.univangers.mashup.tmdb.MovieInfoDto;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class ToVirtualServiceMovieDtoConversor {

    /**
     * On récupère la plupart des données du film depuis TMDb ;
     * de Thrift, on ne garde que la date de visionnage et la note, pour ne pas dupliquer le titre et l'année.
     */
    public static VirtualServiceMovieDTO toVirtualServiceMovieDto(MovieInfoDto movieInfo, MovieDto modelMovie) {
        return new VirtualServiceMovieDTO(
                movieInfo.getTitle(),
                movieInfo.getYear(),
                movieInfo.getGenre(),
                toText(movieInfo.getPoster_path()),
                toVirtualCharacterDtos(movieInfo.getCharacters()),
                modelMovie.getVisualisationDate(),
                modelMovie.getPoints());
    }

    public static List<VirtualCharacterDTO> toVirtualCharacterDtos(List<CharacterDto> characters) {
        List<VirtualCharacterDTO> characterDtos = new ArrayList<>(characters.size());
        for (CharacterDto character : characters) {
            characterDtos.add(toVirtualCharacterDto(character));
        }
        return characterDtos;
    }

    public static VirtualCharacterDTO toVirtualCharacterDto(CharacterDto character) {
        return new VirtualCharacterDTO(
                character.getCharacterName(),
                character.getActorName(),
                toText(character.getImgUrl()),
                character.getBirthday(),
                character.getDeathday(),
                character.getPlaceOfBirth());
    }

    private static String toText(URL url) {
        return url == null ? null : url.toString();
    }
}
