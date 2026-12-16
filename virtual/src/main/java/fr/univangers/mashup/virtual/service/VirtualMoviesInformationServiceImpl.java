package fr.univangers.mashup.virtual.service;

import fr.univangers.mashup.thrift.MovieDto;
import fr.univangers.mashup.thrift.ServiceMovieNotFoundException;
import fr.univangers.mashup.thrift.client.ThriftMovieClientFactory;
import fr.univangers.mashup.tmdb.MovieInfoDto;
import fr.univangers.mashup.tmdb.MovieInfoNotFoundException;
import fr.univangers.mashup.tmdb.MovieInformationClient;
import fr.univangers.mashup.tmdb.MovieInformationClientFactory;
import fr.univangers.mashup.model.dto.VirtualServiceMovieDTO;
import fr.univangers.mashup.virtual.service.exception.ExternalServiceRestException;
import fr.univangers.mashup.virtual.service.exception.InputValidationRestException;
import fr.univangers.mashup.virtual.service.exception.MovieNotFoundRestException;
import org.apache.thrift.TException;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VirtualMoviesInformationServiceImpl implements VirtualMoviesInformationService {

    /**
     * Le modèle (Thrift) est interrogé en premier : il répond plus vite que TMDb et,
     * si le film n'y figure pas, il est inutile d'interroger TMDb.
     */
    @Override
    @RequestMapping(value = "/movies", method = RequestMethod.GET)
    public VirtualServiceMovieDTO findMovieInformation(@RequestParam(name = "title", defaultValue = "") String title)
            throws InputValidationRestException, MovieNotFoundRestException, ExternalServiceRestException {

        if (title.isBlank()) {
            throw new InputValidationRestException("Empty title");
        }
        MovieDto modelMovie;
        try {
            modelMovie = ThriftMovieClientFactory.getClient().findMovieByTitle(title);
        } catch (ServiceMovieNotFoundException e) {
            throw new MovieNotFoundRestException(e.getMessage());
        }
        catch (TException e) {
            throw new ExternalServiceRestException("Thrift service", e);
        }
        MovieInfoDto movieInfo = findTmdbInformation(modelMovie);
        return ToVirtualServiceMovieDtoConversor.toVirtualServiceMovieDto(movieInfo, modelMovie);
    }

    private MovieInfoDto findTmdbInformation(MovieDto modelMovie) throws MovieNotFoundRestException, ExternalServiceRestException {
        MovieInformationClient tmdbClient = MovieInformationClientFactory.getClient();
        try {
            return tmdbClient.findMovieInformation(modelMovie.getTitle(), modelMovie.getYear());
        } catch (MovieInfoNotFoundException e) {
            throw new MovieNotFoundRestException("Film \"" + modelMovie.getTitle() + "\" non trouvé sur TMDB");
        } catch (IllegalStateException e) {
            // Erreurs réseau ou refus de l'API côté module tmdb
            throw new ExternalServiceRestException("TMDb", e);
        }
    }
}
