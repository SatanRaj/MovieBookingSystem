package DaoImpl;

import java.util.List;
import java.util.stream.Collectors;

import Dao.BookingDAO;
import database.InMemoryDatabase;
import model.Booking;

public class bookingDaoImpl implements BookingDAO {
    private final InMemoryDatabase db;
    public bookingDaoImpl(InMemoryDatabase db) { this.db = db; }

    public Booking findById(int id) {
        return db.getBookings().stream().filter(b -> b.getBookingId() == id).findFirst().orElse(null);
    }
    public void add(Booking booking) { db.getBookings().add(booking); }
    public void update(Booking booking) {
        Booking ex = findById(booking.getBookingId());
        if (ex != null) {
            db.getBookings().remove(ex);
            db.getBookings().add(booking);
        }
    }
    public void delete(int id) { db.getBookings().removeIf(b -> b.getBookingId() == id); }
    public List<Booking> findByUser(String userName) {
        return db.getBookings().stream().filter(b -> b.getUserName().equalsIgnoreCase(userName)).collect(Collectors.toList());
    }
    public List<Booking> findByShow(int showId) {
        return db.getBookings().stream().filter(b -> b.getShow().getShowId() == showId).collect(Collectors.toList());
    }
}
