package fr.univangers.mashup.virtual.service.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * film non trouvé : erreur 404
 */
@SuppressWarnings("serial")
@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class MovieNotFoundRestException extends Exception {

    public MovieNotFoundRestException(String message) {
        super(message);
    }
}
