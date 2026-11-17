package fr.univangers.mashup.virtual.service;

import fr.univangers.mashup.thrift.MovieDto;
import fr.univangers.mashup.thrift.MovieService;
import fr.univangers.mashup.thrift.ServiceMovieNotFoundException;
import fr.univangers.mashup.virtual.service.exception.ExternalServiceRestException;
import fr.univangers.mashup.virtual.service.exception.MovieNotFoundRestException;
import org.apache.thrift.TException;
import org.apache.thrift.protocol.TBinaryProtocol;
import org.apache.thrift.transport.THttpClient;

/**
 * Accès au service Thrift : masque le transport et traduit les erreurs Thrift
 * en exceptions du service.
 */
public class ThriftMovieClient {

    private final String serviceUrl;

    public ThriftMovieClient(String serviceUrl) {
        this.serviceUrl = serviceUrl;
    }

    public MovieDto findMovieByTitle(String title) throws MovieNotFoundRestException, ExternalServiceRestException {
        try (THttpClient transport = new THttpClient(serviceUrl)) {
            MovieService.Client client = new MovieService.Client(new TBinaryProtocol(transport));
            return client.findMovieByTitle(title);
        } catch (ServiceMovieNotFoundException e) {
            throw new MovieNotFoundRestException("Film \"" + title + "\" pas trouvé dans Thrift");
        } catch (TException e) {
            throw new ExternalServiceRestException("Thrift movie service", e);
        }
    }
}
