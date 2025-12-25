package service;

import java.util.List;
import model.Show;
import model.Seat;

public interface ShowService {
    List<Show> listAllShows();
    List<Show> getShowsForMovie(int movieId);
    Show getShowById(int showId);
    void addShow(Show show);
    void updateShow(Show show);
    void deleteShow(int showId);
    List<Seat> displayAvailableSeats(int showId);
}
