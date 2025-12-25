package serviceImpl;

import java.util.List;
import java.util.logging.Logger;

import Dao.MovieDAO;
import DaoImpl.movieDaoImpl;
import database.InMemoryDatabase;
import model.Movie;
import service.MovieService;
import exception.InvalidMovieException;

public class MovieServiceImpl implements MovieService {
    private final MovieDAO movieDao;
    private static final Logger logger = Logger.getLogger(MovieServiceImpl.class.getName());

    public MovieServiceImpl(InMemoryDatabase db) {
        this.movieDao = new movieDaoImpl(db);
    }

    public List<Movie> listAllMovies() { return movieDao.findAll(); }
    public Movie getMovieById(int id) throws InvalidMovieException {
        Movie m = movieDao.findById(id);
        if (m == null) throw new InvalidMovieException("Movie not found: " + id);
        return m;
    }
    public void addMovie(Movie movie) {
        movieDao.add(movie);
        logger.info("Movie added: " + movie.getTitle());
    }
    public void updateMovie(Movie movie) throws InvalidMovieException {
        Movie ex = movieDao.findById(movie.getMovieId());
        if (ex == null) throw new InvalidMovieException("Movie not found: " + movie.getMovieId());
        movieDao.update(movie);
        logger.info("Movie updated: " + movie.getTitle());
    }
    public void deleteMovie(int id) throws InvalidMovieException {
        Movie ex = movieDao.findById(id);
        if (ex == null) throw new InvalidMovieException("Movie not found: " + id);
        movieDao.delete(id);
        logger.info("Movie deleted: " + id);
    }
    public List<Movie> searchMovies(String term) { return movieDao.searchByTitleOrGenre(term); }
}
