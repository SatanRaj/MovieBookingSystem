package model;

import java.util.ArrayList;
import java.util.List;

import enums.Genre;

public class Movie {
    private int movieId;
    private String title;
    private Genre genre;
    private int duration; // minutes
    private double basePrice;
    private List<Show> shows = new ArrayList<>();

    public Movie(int movieId, String title, Genre genre, int duration, double basePrice) {
        this.movieId = movieId;
        this.title = title;
        this.genre = genre;
        this.duration = duration;
        this.basePrice = basePrice;
    }

    public int getMovieId() { return movieId; }
    public String getTitle() { return title; }
    public Genre getGenre() { return genre; }
    public int getDuration() { return duration; }
    public double getBasePrice() { return basePrice; }
    public List<Show> getShows() { return shows; }

    public void setShows(List<Show> shows) { this.shows = shows; }
    public void addShow(Show s) { this.shows.add(s); }
    @Override
    public String toString() {
        return "Movie[" + movieId + "] " + title + " | " + genre + " | " + duration + "min | ₹" + basePrice;
    }
}
