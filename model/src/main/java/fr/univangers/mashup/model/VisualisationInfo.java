package fr.univangers.mashup.model;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;

public class VisualisationInfo {
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate date;
    private int rating;

    public VisualisationInfo(){}

    public VisualisationInfo(LocalDate date, int rating)
    {
        this.date = date;
        this.rating = rating;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public int getRating() {
        return rating;
    }

    /**
     * Les notes sont entières, mais movies_100.json contient des notes décimales : elles sont arrondies au chargement.
     */
    public void setRating(double rating) {
        this.rating = (int) Math.round(rating);
    }

    @Override
    public String toString() {
        return "Review : " + rating + "/10 | date : " + date.toString();
    }
}
