package fr.univangers.mashup.virtual.service;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Fabrique (singleton) du client Thrift : l'URL du service est lue dans le fichier de configuration.
 */
public class ThriftMovieClientFactory {

    private static final String CONFIGURATION_FILE = "/application.properties";
    private static final String SERVICE_URL_PARAMETER = "thrift.movie-service.url";

    private static ThriftMovieClient client = null;

    private ThriftMovieClientFactory() {}

    private static ThriftMovieClient getInstance() {
        Properties properties = new Properties();
        try (InputStream inputStream = ThriftMovieClientFactory.class.getResourceAsStream(CONFIGURATION_FILE)) {
            if (inputStream == null) {
                throw new IllegalStateException(CONFIGURATION_FILE + " not found");
            }
            properties.load(inputStream);
        } catch (IOException e) {
            throw new IllegalStateException("Cannot read " + CONFIGURATION_FILE, e);
        }

        String serviceUrl = properties.getProperty(SERVICE_URL_PARAMETER);
        if (serviceUrl == null || serviceUrl.isBlank()) {
            throw new IllegalStateException("Missing parameter " + SERVICE_URL_PARAMETER + " in " + CONFIGURATION_FILE);
        }
        return new ThriftMovieClient(serviceUrl);
    }

    public static synchronized ThriftMovieClient getClient() {
        if (client == null) {
            client = getInstance();
        }
        return client;
    }
}
