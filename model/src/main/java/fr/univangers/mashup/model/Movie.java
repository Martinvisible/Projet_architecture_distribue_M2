package fr.univangers.mashup.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Movie {
    private String title;
    private short year;
    @JsonProperty("visualisationinfo")
    private VisualisationInfo visualisationInfo;

    public Movie(){}

    public Movie(String title, short year, VisualisationInfo visualisationInfo)
    {
        this.title = title;
        this.year = year;
        this.visualisationInfo = visualisationInfo;
    }
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public short getYear() {
        return year;
    }

    public void setYear(short year) {
        this.year = year;
    }

    public VisualisationInfo getVisualisationInfo() {
        return visualisationInfo;
    }

    public void setVisualisationInfo(VisualisationInfo visualisationInfo) {
        this.visualisationInfo = visualisationInfo;
    }

    @Override
    public String toString()
    {
        return "Title : " + title + " | "
             + "Year : " + year + " | "
             + String.valueOf(visualisationInfo);
    }
}
