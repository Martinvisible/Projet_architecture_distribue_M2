public interface MovieInformationClient {

    MovieInfoDto findMovieInformation(String title)
        throws MovieInfoNotFoundException;
}
