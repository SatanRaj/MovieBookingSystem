package database;

import java.time.LocalDateTime;
import java.util.*;
import enums.Genre;
import enums.SeatType;
import model.Movie;
import model.Show;
import model.Seat;

/**
 * Simple singleton in-memory DB. Preloads sample movies, shows, and seats.
 */
public class InMemoryDatabase {
    private static InMemoryDatabase instance;
    private final List<Movie> movies = new ArrayList<>();
    private final List<Show> shows = new ArrayList<>();
    private final List<model.Booking> bookings = new ArrayList<>();

    private InMemoryDatabase() {
        loadSampleData();
    }

    public static synchronized InMemoryDatabase getInstance() {
        if (instance == null) instance = new InMemoryDatabase();
        return instance;
    }

    public List<Movie> getMovies() { return movies; }
    public List<Show> getShows() { return shows; }
    public List<model.Booking> getBookings() { return bookings; }

    private void loadSampleData() {
        // Movies
        Movie m1 = new Movie(1, "The Matrix", Genre.SCI_FI, 136, 200.0);
        Movie m2 = new Movie(2, "Dune", Genre.SCI_FI, 155, 250.0);
        Movie m3 = new Movie(3, "The Shawshank Redemption", Genre.DRAMA, 142, 180.0);

        movies.add(m1);
        movies.add(m2);
        movies.add(m3);

        // Shows for each movie - totalSeats = 30
        int totalSeats = 30;
        Show s1 = new Show(1, 1, 1, LocalDateTime.now().plusDays(0).withHour(10).withMinute(0), totalSeats);
        Show s2 = new Show(2, 1, 2, LocalDateTime.now().plusDays(0).withHour(14).withMinute(30), totalSeats);
        Show s3 = new Show(3, 2, 1, LocalDateTime.now().plusDays(0).withHour(18).withMinute(45), totalSeats);
        Show s4 = new Show(4, 3, 1, LocalDateTime.now().plusDays(1).withHour(11).withMinute(0), totalSeats);

        // Seed seats for each show
        seedSeats(s1);
        seedSeats(s2);
        seedSeats(s3);
        seedSeats(s4);

        shows.addAll(Arrays.asList(s1, s2, s3, s4));

        // Link shows to movies
        m1.addShow(s1);
        m1.addShow(s2);
        m2.addShow(s3);
        m3.addShow(s4);
    }

    private void seedSeats(Show s) {
        List<Seat> seats = new ArrayList<>();
        for (int i = 1; i <= s.getTotalSeats(); i++) {
            // seat type distribution:
            SeatType type = SeatType.STANDARD;
            double mod = 1.0;
            if (i <= 4) { type = SeatType.VIP; mod = 2.0; }
            else if (i <= 10) { type = SeatType.PREMIUM; mod = 1.4; }
            seats.add(new Seat(i, type, mod));
        }
        s.setSeats(seats);
    }
}
