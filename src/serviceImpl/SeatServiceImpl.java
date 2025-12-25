package serviceImpl;

import java.util.List;
import java.util.logging.Logger;

import Dao.SeatDAO;
import DaoImpl.seatDaoImpl;
import database.InMemoryDatabase;
import model.Seat;
import model.Show;
import Dao.ShowDAO;
import DaoImpl.showDaoImpl;
import service.SeatService;

public class SeatServiceImpl implements SeatService {
    private final SeatDAO seatDao;
    private final ShowDAO showDao;
    private static final Logger logger = Logger.getLogger(SeatServiceImpl.class.getName());

    public SeatServiceImpl(InMemoryDatabase db) {
        this.seatDao = new seatDaoImpl(db);
        this.showDao = new showDaoImpl(db);
    }

    public List<Seat> getSeatsForShow(int showId) { return seatDao.findSeatsByShowId(showId); }

    public Seat getSeat(int showId, int seatNumber) {
        return getSeatsForShow(showId).stream().filter(s -> s.getSeatNumber() == seatNumber).findFirst().orElse(null);
    }

    public void bookSeat(int showId, int seatNumber) {
        Seat s = getSeat(showId, seatNumber);
        if (s == null) return;
        s.setBooked(true);
        seatDao.updateSeat(showId, s);
        logger.info("Seat booked: show=" + showId + " seat=" + seatNumber);
    }

    public void releaseSeat(int showId, int seatNumber) {
        Seat s = getSeat(showId, seatNumber);
        if (s == null) return;
        s.setBooked(false);
        seatDao.updateSeat(showId, s);
        logger.info("Seat released: show=" + showId + " seat=" + seatNumber);
    }
}
