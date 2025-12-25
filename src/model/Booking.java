package model;

import java.time.LocalDateTime;
import java.util.List;

import enums.BookingStatus;

public class Booking {
    private int bookingId;
    private String userName;
    private Show show;
    private List<Seat> bookedSeats;
    private double totalAmount;
    private LocalDateTime bookingTime;
    private BookingStatus status;

    public Booking(int bookingId, String userName, Show show, List<Seat> bookedSeats, double totalAmount) {
        this.bookingId = bookingId;
        this.userName = userName;
        this.show = show;
        this.bookedSeats = bookedSeats;
        this.totalAmount = totalAmount;
        this.bookingTime = LocalDateTime.now();
        this.status = BookingStatus.CONFIRMED;
    }

    public int getBookingId() { return bookingId; }
    public String getUserName() { return userName; }
    public Show getShow() { return show; }
    public List<Seat> getBookedSeats() { return bookedSeats; }
    public double getTotalAmount() { return totalAmount; }
    public LocalDateTime getBookingTime() { return bookingTime; }
    public BookingStatus getStatus() { return status; }

    public void setStatus(BookingStatus status) { this.status = status; }

    @Override
    public String toString() {
        return "Booking[" + bookingId + "] user=" + userName + " show=" + show.getShowId()
                + " seats=" + bookedSeats.stream().map(s -> String.valueOf(s.getSeatNumber())).toList()
                + " total=₹" + totalAmount + " status=" + status;
    }
}
