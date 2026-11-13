package fr.univangers.mashup.virtual.service.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Un service distant (Thrift ou TMDb) est injoignable ou a renvoyé une erreur :
 * ce n'est la faute ni du client ni de ce service : 502 Bad Gateway.
 */
@SuppressWarnings("serial")
@ResponseStatus(value = HttpStatus.BAD_GATEWAY)
public class ExternalServiceRestException extends Exception {

    public ExternalServiceRestException(String serviceName, Throwable cause) {
        super(serviceName + " is unavailable: " + cause.getMessage(), cause);
    }
}
