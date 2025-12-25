package serviceImpl;

import java.util.List;
import java.util.logging.Logger;

import Dao.ShowDAO;
import DaoImpl.showDaoImpl;
import database.InMemoryDatabase;
import model.Show;
import model.Seat;
import service.ShowService;
import service.MovieService;

public class ShowServiceImpl implements ShowService {
    private final ShowDAO showDao;
    private final MovieService movieService;
    private static final Logger logger = Logger.getLogger(ShowServiceImpl.class.getName());

    public ShowServiceImpl(InMemoryDatabase db, MovieService movieService) {
        this.showDao = new showDaoImpl(db);
        this.movieService = movieService;
    }

    public List<Show> listAllShows() { return showDao.findAll(); }

    public List<Show> getShowsForMovie(int movieId) { return showDao.findShowsByMovieId(movieId); }

    public Show getShowById(int showId) { return showDao.findById(showId); }

    public void addShow(Show show) {
        showDao.add(show);
        logger.info("Show added: " + show);
    }
    public void updateShow(Show show) {
        showDao.update(show);
        logger.info("Show updated: " + show);
    }
    public void deleteShow(int showId) {
        showDao.delete(showId);
        logger.info("Show deleted: " + showId);
    }
    public List<Seat> displayAvailableSeats(int showId) {
        Show s = showDao.findById(showId);
        if (s == null) return List.of();
        return s.getSeats().stream().filter(seat -> !seat.isBooked()).toList();
    }
}
