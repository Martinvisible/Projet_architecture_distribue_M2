package fr.univangers.mashup.client;


import java.time.LocalDate;
import java.util.Scanner;

import fr.univangers.mashup.thrift.MovieDto;
import org.apache.thrift.TException;
import fr.univangers.mashup.thrift.MovieService;
import fr.univangers.mashup.thrift.ServiceMovieNotFoundException;

public class CommandLineClient {
    private MovieService.Client thriftClient;
    private final Scanner scanner;

    public CommandLineClient() {
        this.scanner = new Scanner(System.in);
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
            MovieDto movieDto = this.thriftClient.findMovieByTitle(title);
            System.out.println("titre :" + movieDto.getTitle() + " annee de sortie : " + movieDto.getYear());
        } catch (ServiceMovieNotFoundException var3) {
            System.out.println("Movie not found.");
        } catch (TException e) {
            System.out.println("Failed to search movie: " + e.getMessage());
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

    }

    public static void main(String[] args) {
        (new CommandLineClient()).run();
    }
}
