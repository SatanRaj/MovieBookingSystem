package service;

import java.util.List;
import model.Seat;

public interface SeatService {
    List<Seat> getSeatsForShow(int showId);
    Seat getSeat(int showId, int seatNumber);
    void bookSeat(int showId, int seatNumber);
    void releaseSeat(int showId, int seatNumber);
}
