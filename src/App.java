import java.time.LocalDateTime;
import java.util.*;
import java.util.logging.Logger;

import enums.Genre;
import enums.SeatType;
import model.Movie;
import model.Seat;
import model.Show;
import model.Booking;
import service.MovieService;
import service.ShowService;
import service.SeatService;
import service.BookingService;
import serviceImpl.MovieServiceImpl;
import serviceImpl.ShowServiceImpl;
import serviceImpl.SeatServiceImpl;
import serviceImpl.BookingServiceImpl;
import util.InputValidator;
import util.MenuPrinter;
import database.InMemoryDatabase;
import exception.InvalidBookingException;
import exception.InvalidMovieException;
import exception.SeatNotAvailableException;

public class App {
    private static final Logger logger = Logger.getLogger(App.class.getName());

    public static void main(String[] args) {
        // Initialize database (loads sample data)
        InMemoryDatabase db = InMemoryDatabase.getInstance();

        MovieService movieService = new MovieServiceImpl(db);
        ShowService showService = new ShowServiceImpl(db, movieService);
        SeatService seatService = new SeatServiceImpl(db);
        BookingService bookingService = new BookingServiceImpl(db, showService, seatService);

        Scanner sc = new Scanner(System.in);
        while (true) {
            MenuPrinter.printMainMenu();
            int choice = InputValidator.readInt(sc, "Choose an option: ");
            try {
                switch (choice) {
                    case 1:
                        movieService.listAllMovies().forEach(m -> {
                            System.out.println(m);
                            System.out.println("  Shows:");
                            showService.getShowsForMovie(m.getMovieId()).forEach(s -> System.out.println("    " + s));
                        });
                        break;
                    case 2:
                        String term = InputValidator.readString(sc, "Enter title or genre (Title or GENRE): ");
                        List<Movie> found = movieService.searchMovies(term);
                        if (found.isEmpty()) System.out.println("No movies found.");
                        else found.forEach(System.out::println);
                        break;
                    case 3:
                        int mId = InputValidator.readInt(sc, "Enter movie id: ");
                        showService.getShowsForMovie(mId).forEach(System.out::println);
                        break;
                    case 4:
                        int showId = InputValidator.readInt(sc, "Enter show id: ");
                        showService.displayAvailableSeats(showId).forEach(s -> System.out.print(s.getSeatNumber() + "(" + s.getType() + ") "));
                        System.out.println();
                        String userName = InputValidator.readString(sc, "Your name: ");
                        String seatsCSV = InputValidator.readString(sc, "Enter seat numbers (comma separated): ");
                        List<Integer> seatNums = InputValidator.parseSeatNumbers(seatsCSV);
                        Booking booking = bookingService.createBooking(userName, showId, seatNums);
                        System.out.println("Booking success: " + booking);
                        break;
                    case 5:
                        int bookingId = InputValidator.readInt(sc, "Enter booking id to cancel: ");
                        bookingService.cancelBooking(bookingId);
                        System.out.println("Booking cancelled.");
                        break;
                    case 6:
                        System.out.println("Exiting... Goodbye!");
                        sc.close();
                        return;
                    default:
                        System.out.println("Invalid option. Try again.");
                }
            } catch (SeatNotAvailableException | InvalidBookingException | InvalidMovieException ex) {
                logger.warning("Operation failed: " + ex.getMessage());
                System.out.println("Error: " + ex.getMessage());
            } catch (Exception ex) {
                logger.severe("Unexpected error: " + ex.getMessage());
                ex.printStackTrace();
            }
            System.out.println();
        }
    }
}
