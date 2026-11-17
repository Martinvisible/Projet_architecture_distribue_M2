package client;

import org.apache.thrift.TException;
import org.apache.thrift.protocol.TBinaryProtocol;
import org.apache.thrift.protocol.TProtocol;
import org.apache.thrift.transport.THttpClient;
import org.apache.thrift.transport.TTransport;
import org.apache.thrift.transport.TTransportException;
import org.example.thrift.MovieDto;
import org.example.thrift.MovieService;
import org.example.thrift.ServiceMovieNotFoundException;

import java.util.Scanner;
import java.time.LocalDate;

import static java.lang.Integer.parseInt;

public class CommandLineClient {

    private MovieService.Client thriftClient;
    private final Scanner scanner = new Scanner(System.in);

    /**
     * Start the CommandLineClient and wait for the client to interact.
     */
    public void run() {
        thriftClient = getClient();

        boolean running = true;

        while (running) {
            System.out.println("\n=== Client ===");
            System.out.println("1. Find movie information");
            System.out.println("2. Add a movie");
            System.out.println("0. Exit");
            System.out.print("Your choice: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> findMovieInformation();
                case "2" -> addMovie();
                case "0" -> running = false;
                default -> System.out.println("Invalid choice.");
            }
        }

        scanner.close();
    }

    /**
     * Search a movie with the title wrote by the client and print its information.
     */
    private void findMovieInformation() {
        System.out.print("Enter movie title: ");
        String title = scanner.nextLine();
        try {
            thriftClient.findMovieByTitle(title);
        }
        catch (ServiceMovieNotFoundException e) {
            System.out.println("Movie not found.");
        }
        catch (TException e) {
            System.out.println("Failed to search movie: " + e.getMessage());
        }
    }

    /**
     * Add movie from information wrote by the client.
     */
    private void addMovie() {

        int year;
        int rating;

        System.out.println("Enter movie informations. ");
        System.out.print("Enter movie title: ");
        String title = scanner.nextLine();

        while (true) {
            System.out.print("Enter movie year release: ");
            String yearString = scanner.nextLine();
            try {
                year = parseInt(yearString);
                break;
            } catch (NumberFormatException e) {
                System.out.print("Wrong year format, try again.");
            }
        }

        while (true) {
            System.out.print("Enter movie rating between 0 and 10 included: ");
            String ratingString = scanner.nextLine();
            try {
                rating = parseInt(ratingString);
                if (rating >= 0 && rating <= 10)
                    break;
                else
                    System.out.println("Rating is outside the allowed range. Enter a rating between 0 and 10.");
            } catch (NumberFormatException e) {
                System.out.print("Wrong rating format, try again.");
            }
        }

        MovieDto movieDto = new MovieDto(title, year, LocalDate.now().toString(), rating);

        try {
            thriftClient.addMovie(movieDto);
        } catch (TException e) {
            System.out.println("Failed to add movie: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new CommandLineClient().run();
    }

    private static MovieService.Client getClient() {

        try {
            //TODO: Configurer un serveur Tomcat pour déployer le service Thrift et changer l'url.
            TTransport transport = new THttpClient("http://localhost:8080/thrift-example/thrift/movie");
            TProtocol protocol = new TBinaryProtocol(transport);

            return new MovieService.Client(protocol);

        } catch (TTransportException e) {
            throw new RuntimeException(e);
        }

    }
}
