package fr.univangers.mashup.client;


import java.io.IOException;
import java.util.Scanner;

import fr.univangers.mashup.model.dto.VirtualServiceMovieDTO;

public class CommandLineClient {
    private final Scanner scanner;
    private final RestServiceClient restClient;

    public CommandLineClient() {
        String baseUrl = "http://localhost:8080";
        scanner = new Scanner(System.in);
        restClient = new RestServiceClient(baseUrl);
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
                    // this.addMovie();
                    System.out.println("choix d'ajout de film");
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
            System.out.println("\n" + " ----------- " + "\n");
            System.out.println("Titre : " + movie.getTitle());
            System.out.println("Année : " + movie.getYear());
            System.out.println("Genres : " + String.join(", ", movie.getGenres()));
            System.out.println("Vu le : " + movie.getVisualisationDate() + " (note : " + movie.getPoints() + "/10)");
            System.out.println("Personnages principaux :");
            movie.getCharacters().stream().limit(5).forEach(c ->
                    System.out.println("  - " + c.getCharacterName() + " : " + c.getActorName()));
            System.out.println("\n" + " ----------- " + "\n");
        }
        catch (IOException | RuntimeException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    /*private void addMovie() {
        System.out.println("Enter movie informations. ");
        System.out.print("Enter movie title: ");
        String title = this.scanner.nextLine();

        int year;
        while(true) {
            System.out.print("Enter movie year release: ");
            String yearString = this.scanner.nextLine();

            try {
                year = Integer.parseInt(yearString);
                break;
            } catch (NumberFormatException var8) {
                System.out.print("Wrong year format, try again.");
            }
        }

        int rating;
        while(true) {
            System.out.print("Enter movie rating between 0 and 10 included: ");
            String ratingString = this.scanner.nextLine();

            try {
                rating = Integer.parseInt(ratingString);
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
        } catch (TException e) {
            System.out.println("Failed to add movie: " + e.getMessage());
        }

    }*/

    public static void main(String[] args) {
        CommandLineClient client = new CommandLineClient();
        client.run();
    }
}
