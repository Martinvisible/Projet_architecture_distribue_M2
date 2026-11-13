package fr.univangers.mashup.virtual.service;

import fr.univangers.mashup.virtual.service.dto.VirtualServiceMovieDTO;
import fr.univangers.mashup.virtual.service.exception.ExternalServiceRestException;
import fr.univangers.mashup.virtual.service.exception.InputValidationRestException;
import fr.univangers.mashup.virtual.service.exception.MovieNotFoundRestException;

/**
 * Façade du service : combine les informations du modèle (Thrift) et de TMDb.
 */
public interface VirtualMoviesInformationService {

    VirtualServiceMovieDTO findMovieInformation(String title)
            throws InputValidationRestException, MovieNotFoundRestException, ExternalServiceRestException;
}
