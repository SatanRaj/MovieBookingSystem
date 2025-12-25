package Dao;

import java.util.List;
import model.Seat;

public interface SeatDAO {
    List<Seat> findSeatsByShowId(int showId);
    void updateSeat(int showId, Seat seat);
}
