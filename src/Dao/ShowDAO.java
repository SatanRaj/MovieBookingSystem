package Dao;

import java.util.List;
import model.Show;

public interface ShowDAO {
    Show findById(int id);
    List<Show> findAll();
    void add(Show show);
    void update(Show show);
    void delete(int showId);
    List<Show> findShowsByMovieId(int movieId);
}
