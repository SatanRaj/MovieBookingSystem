package model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Show {
    private int showId;
    private int movieId;
    private int screenNumber;
    private LocalDateTime startTime;
    private List<Seat> seats = new ArrayList<>();
    private int totalSeats;

    public Show(int showId, int movieId, int screenNumber, LocalDateTime startTime, int totalSeats) {
        this.showId = showId;
        this.movieId = movieId;
        this.screenNumber = screenNumber;
        this.startTime = startTime;
        this.totalSeats = totalSeats;
    }

    public int getShowId() { return showId; }
    public int getMovieId() { return movieId; }
    public int getScreenNumber() { return screenNumber; }
    public LocalDateTime getStartTime() { return startTime; }
    public List<Seat> getSeats() { return seats; }
    public int getTotalSeats() { return totalSeats; }

    public void setSeats(List<Seat> seats) { this.seats = seats; }

    public long availableSeatCount() {
        return seats.stream().filter(s -> !s.isBooked()).count();
    }

    @Override
    public String toString() {
        return "Show[" + showId + "] MovieId:" + movieId + " | Screen " + screenNumber +
               " | " + startTime + " | Available: " + availableSeatCount() + "/" + totalSeats;
    }
}
