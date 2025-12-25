package Dao;

import java.util.List;
import model.Booking;

public interface BookingDAO {
    Booking findById(int id);
    void add(Booking booking);
    void update(Booking booking);
    void delete(int id);
    List<Booking> findByUser(String userName);
    List<Booking> findByShow(int showId);
}
