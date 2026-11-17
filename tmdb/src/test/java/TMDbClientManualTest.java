import fr.univangers.mashup.tmdb.*;

import java.util.Scanner;

public class TMDbClientManualTest {

    public static void main(String[] args) throws MovieInfoNotFoundException {
        Scanner scanner = new Scanner(System.in);
        MovieInformationClient client =
                MovieInformationClientFactory.getClient();

        while(true) {
            System.out.print("Saisir le titre d'un film (écrire \"exit\" pour sortir): ");
            String saisie = scanner.nextLine();
            if(saisie.equalsIgnoreCase("exit")) {return;}

            MovieInfoDto movie = client.findMovieInformation(saisie);
            System.out.println("Titre : " + movie.getTitle());
            System.out.println("Année : " + movie.getYear());
            System.out.println("Genres : " + movie.getGenre());
            System.out.println("Affiche : " + movie.getPoster_path());
            System.out.println("Nombre d'acteurs : " + movie.getCharacters().size());
            for (CharacterDto character : movie.getCharacters()) {
                System.out.println(character.getCharacterName() + " : " + character.getActorName());
            }
        }
    }
}