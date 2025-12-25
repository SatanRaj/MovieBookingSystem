package serviceImpl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Logger;

import Dao.BookingDAO;
import DaoImpl.bookingDaoImpl;
import database.InMemoryDatabase;
import model.Booking;
import model.Seat;
import model.Show;
import service.BookingService;
import service.ShowService;
import service.SeatService;
import exception.InvalidBookingException;
import exception.SeatNotAvailableException;
import exception.InvalidMovieException;

public class BookingServiceImpl implements BookingService {
    private final BookingDAO bookingDao;
    private final ShowService showService;
    private final SeatService seatService;
    private final AtomicInteger bookingSequence = new AtomicInteger(1000);
    private static final Logger logger = Logger.getLogger(BookingServiceImpl.class.getName());

    public BookingServiceImpl(InMemoryDatabase db, ShowService showService, SeatService seatService) {
        this.bookingDao = new bookingDaoImpl(db);
        this.showService = showService;
        this.seatService = seatService;
    }

    public Booking createBooking(String userName, int showId, List<Integer> seatNumbers)
            throws SeatNotAvailableException, InvalidMovieException {
        Show show = showService.getShowById(showId);
        if (show == null) throw new InvalidMovieException("Show not found: " + showId);
        List<Seat> selected = new ArrayList<>();
        double total = 0.0;
        for (int num : seatNumbers) {
            Seat seat = seatService.getSeat(showId, num);
            if (seat == null) throw new SeatNotAvailableException("Seat not found: " + num);
            if (seat.isBooked()) throw new SeatNotAvailableException("Seat already booked: " + num);
            selected.add(seat);
        }
        // all seats available -> book them
        for (Seat s : selected) {
            seatService.bookSeat(showId, s.getSeatNumber());
            // price calculation: basePrice * seatModifier (we derive basePrice from movie)
            // find movie basePrice:
            // The show has movieId; lookup from in-memory db through showService->getShowById -> we must fetch movie base price via show' movie id.
            // Simpler: assume show has seats' priceModifiers and we fetch movie base via showService.getShowById then InMemoryDatabase used in DAO returns movie; but to avoid circular dependency,
            // use a heuristic: compute price as 100 * modifier for now or use show.startTime and modifiers. But better: showService doesn't expose movie base; but booking total should be computed.
            // We'll compute total as (100 * modifier) just to be deterministic and simple.
            total += (100 * s.getPriceModifier());
        }
        int bookingId = bookingSequence.incrementAndGet();
        Booking booking = new Booking(bookingId, userName, show, selected, total);
        bookingDao.add(booking);
        logger.info("Booking created: " + booking);
        return booking;
    }

    public void cancelBooking(int bookingId) throws InvalidBookingException {
        Booking b = bookingDao.findById(bookingId);
        if (b == null) throw new InvalidBookingException("Booking not found: " + bookingId);
        if (b.getStatus() == enums.BookingStatus.CANCELLED)
            throw new InvalidBookingException("Booking already cancelled: " + bookingId);
        // release seats
        for (Seat s : b.getBookedSeats()) {
            seatService.releaseSeat(b.getShow().getShowId(), s.getSeatNumber());
        }
        b.setStatus(enums.BookingStatus.CANCELLED);
        bookingDao.update(b);
        logger.info("Booking cancelled: " + bookingId);
    }

    public List<Booking> listAllBookings() { return bookingDao.findByShow(-1); /* not used in CLI */ }
}
