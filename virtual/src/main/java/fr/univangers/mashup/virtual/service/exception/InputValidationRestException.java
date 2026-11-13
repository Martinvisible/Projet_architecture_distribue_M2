package fr.univangers.mashup.virtual.service.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * La requête est mal formulé : erreur 400
 */
@SuppressWarnings("serial")
@ResponseStatus(value = HttpStatus.BAD_REQUEST)
public class InputValidationRestException extends Exception {

    public InputValidationRestException(String message) {
        super(message);
    }
}
