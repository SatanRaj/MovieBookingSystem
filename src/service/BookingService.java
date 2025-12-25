package service;

import java.util.List;
import model.Booking;
import exception.InvalidBookingException;
import exception.SeatNotAvailableException;
import exception.InvalidMovieException;

public interface BookingService {
    Booking createBooking(String userName, int showId, List<Integer> seatNumbers)
            throws SeatNotAvailableException, InvalidMovieException;
    void cancelBooking(int bookingId) throws InvalidBookingException;
    List<Booking> listAllBookings();
}
