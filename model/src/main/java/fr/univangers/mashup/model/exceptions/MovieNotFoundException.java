package fr.univangers.mashup.model.exceptions;

public class MovieNotFoundException extends Exception{

    private String title;

    public MovieNotFoundException(String title)
    {
        super("/!\\ Movie \""+title+"\" not found");
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}
