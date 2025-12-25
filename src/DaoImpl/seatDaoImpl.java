package DaoImpl;

import java.util.List;
import Dao.SeatDAO;
import database.InMemoryDatabase;
import model.Seat;
import model.Show;

public class seatDaoImpl implements SeatDAO {
    private final InMemoryDatabase db;
    public seatDaoImpl(InMemoryDatabase db) { this.db = db; }

    public List<Seat> findSeatsByShowId(int showId) {
        Show s = db.getShows().stream().filter(sh -> sh.getShowId() == showId).findFirst().orElse(null);
        if (s == null) return List.of();
        return s.getSeats();
    }

    public void updateSeat(int showId, Seat seat) {
        Show s = db.getShows().stream().filter(sh -> sh.getShowId() == showId).findFirst().orElse(null);
        if (s == null) return;
        s.getSeats().removeIf(se -> se.getSeatNumber() == seat.getSeatNumber());
        s.getSeats().add(seat);
    }
}
