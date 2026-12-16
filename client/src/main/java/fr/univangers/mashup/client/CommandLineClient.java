package fr.univangers.mashup.client;


import java.io.IOException;
import java.time.LocalDate;
import java.util.Scanner;

import fr.univangers.mashup.model.dto.VirtualServiceMovieDTO;
import fr.univangers.mashup.thrift.MovieDto;
import fr.univangers.mashup.thrift.ServiceInputValidationException;
import fr.univangers.mashup.thrift.client.ThriftMovieClientFactory;
import fr.univangers.mashup.thrift.client.ThriftMovieClient;
import org.apache.thrift.TException;

public class CommandLineClient {
    private final Scanner scanner;
    private final RestServiceClient restClient;
    private final ThriftMovieClient thriftClient;
    public CommandLineClient() {
        String baseUrl = "http://localhost:8080";
        scanner = new Scanner(System.in);
        restClient = new RestServiceClient(baseUrl);
        thriftClient = ThriftMovieClientFactory.getClient();
    }

    public void run() {
        boolean running = true;

        while(running) {
            System.out.println("\n=== Client ===");
            System.out.println("1. Find movie information");
            System.out.println("2. Add a movie");
            System.out.println("0. Exit");
            System.out.print("Your choice: ");
            switch (this.scanner.nextLine()) {
                case "1":
                    this.findMovieInformation();
                    break;
                case "2":
                    this.addMovie();
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }

        this.scanner.close();
    }

    private void findMovieInformation() {
        System.out.print("Enter movie title: ");
        String title = this.scanner.nextLine();

        try {
            VirtualServiceMovieDTO movie = restClient.getMovieInformation(title);
            System.out.println("\n-----------");
            System.out.println("Titre : " + movie.getTitle());
            System.out.println("Année : " + movie.getYear());
            System.out.println("Genres : " + String.join(", ", movie.getGenres()));
            System.out.println("Vu le : " + movie.getVisualisationDate() + " (note : " + movie.getPoints() + "/10)");
            System.out.println("Personnages principaux :");
            movie.getCharacters().stream().limit(5).forEach(c ->
                    System.out.println("  - " + c.getCharacterName() + " : " + c.getActorName()));
            System.out.println("-----------\n");
        }
        catch (IOException | RuntimeException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    private void addMovie() {
        System.out.println("Enter movie informations. ");
        System.out.print("Enter movie title: ");
        String title = this.scanner.nextLine();

        int year;
        while(true) {
            System.out.print("Enter movie year release: ");
            String yearString = this.scanner.nextLine();

            try {
                year = Short.parseShort(yearString);
                break;
            } catch (NumberFormatException var8) {
                System.out.print("Wrong year format, try again.");
            }
        }

        double rating;
        while(true) {
            System.out.print("Enter movie rating between 0 and 10 included: ");
            String ratingString = this.scanner.nextLine();

            try {
                rating = Double.parseDouble(ratingString.replace(',', '.'));
                if (rating >= 0 && rating <= 10) {
                    break;
                }

                System.out.println("Rating is outside the allowed range. Enter a rating between 0 and 10.");
            } catch (NumberFormatException var7) {
                System.out.print("Wrong rating format, try again.");
            }
        }

        MovieDto movieDto = new MovieDto(title, year, LocalDate.now().toString(), rating);

        try {
            this.thriftClient.addMovie(movieDto);
            System.out.println("Movie \"" + title + "\" saved.");
        }
        catch (ServiceInputValidationException e) {
            System.out.println("Movie rejected: " + e.getMessage());
        }
        catch (TException e) {
            System.out.println("Failed to add movie: " + e.getMessage());
        }

    }

    public static void main(String[] args) {
        CommandLineClient client = new CommandLineClient();
        client.run();
    }
}
