package DaoImpl;

import java.util.List;
import java.util.stream.Collectors;

import Dao.ShowDAO;
import database.InMemoryDatabase;
import model.Show;

public class showDaoImpl implements ShowDAO {
    private final InMemoryDatabase db;
    public showDaoImpl(InMemoryDatabase db) { this.db = db; }

    public Show findById(int id) { return db.getShows().stream().filter(s -> s.getShowId() == id).findFirst().orElse(null); }
    public List<Show> findAll() { return db.getShows(); }
    public void add(Show show) { db.getShows().add(show); }
    public void update(Show show) {
        Show ex = findById(show.getShowId());
        if (ex != null) {
            db.getShows().remove(ex);
            db.getShows().add(show);
        }
    }
    public void delete(int showId) { db.getShows().removeIf(s -> s.getShowId() == showId); }
    public List<Show> findShowsByMovieId(int movieId) {
        return db.getShows().stream().filter(s -> s.getMovieId() == movieId).collect(Collectors.toList());
    }
}
