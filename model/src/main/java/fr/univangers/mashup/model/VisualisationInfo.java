package fr.univangers.mashup.model;

import java.util.Date;

public class VisualisationInfo {
    private Date date;
    private double rating;

    public VisualisationInfo(){}

    public VisualisationInfo(Date date, double rating)
    {
        this.date = date;
        this.rating = rating;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }
}
