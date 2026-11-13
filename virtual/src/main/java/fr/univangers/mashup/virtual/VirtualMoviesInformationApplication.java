package fr.univangers.mashup.virtual;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

/**
 * Hérite de SpringBootServletInitializer pour que l'application (packagée en war)
 * soit démarrée par le serveur de Gretty.
 */
@SpringBootApplication
public class VirtualMoviesInformationApplication extends SpringBootServletInitializer {

    public static void main(String[] args) {
        SpringApplication.run(VirtualMoviesInformationApplication.class, args);
    }
}
