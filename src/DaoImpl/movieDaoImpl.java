package DaoImpl;

import java.util.List;
import java.util.stream.Collectors;

import Dao.MovieDAO;
import database.InMemoryDatabase;
import model.Movie;

public class movieDaoImpl implements MovieDAO {
    private final InMemoryDatabase db;

    public movieDaoImpl(InMemoryDatabase db) { this.db = db; }

    public Movie findById(int id) { return db.getMovies().stream().filter(m -> m.getMovieId() == id).findFirst().orElse(null); }
    public List<Movie> findAll() { return db.getMovies(); }
    public void add(Movie movie) { db.getMovies().add(movie); }
    public void update(Movie movie) {
        Movie existing = findById(movie.getMovieId());
        if (existing != null) {
            db.getMovies().remove(existing);
            db.getMovies().add(movie);
        }
    }
    public void delete(int movieId) {
        db.getMovies().removeIf(m -> m.getMovieId() == movieId);
    }
    public List<Movie> searchByTitleOrGenre(String term) {
        final String t = term.toLowerCase();
        return db.getMovies().stream()
                .filter(m -> m.getTitle().toLowerCase().contains(t) || m.getGenre().name().toLowerCase().contains(t))
                .collect(Collectors.toList());
    }
}
