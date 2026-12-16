package fr.univangers.mashup.thrift.client;

import fr.univangers.mashup.thrift.MovieDto;
import fr.univangers.mashup.thrift.MovieService;
import fr.univangers.mashup.thrift.ServiceInputValidationException;
import fr.univangers.mashup.thrift.ServiceMovieNotFoundException;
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

    public MovieDto findMovieByTitle(String title) throws ServiceMovieNotFoundException, TException {
        try (THttpClient transport = new THttpClient(serviceUrl)) {
            MovieService.Client client = new MovieService.Client(new TBinaryProtocol(transport));
            return client.findMovieByTitle(title);
        }
    }

    public void addMovie(MovieDto movie) throws ServiceInputValidationException, TException {
        try (THttpClient transport = new THttpClient(serviceUrl)) {
            MovieService.Client client = new MovieService.Client(new TBinaryProtocol(transport));
            client.addMovie(movie);
        }
    }

}
