import java.util.ArrayList;
import java.util.Scanner;

public class MovieTicketBooking {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Movie> movies = new ArrayList<>();
    static ArrayList<Booking> bookings = new ArrayList<>();
    static int nextBookingId = 1001;

    // Add movies
    public static void addMovies() {
        movies.add(new Movie("Geetha Govindam", "Romantic Comedy", 150));
        movies.add(new Movie("Sita Ramam", "Romantic Drama", 200));
        movies.add(new Movie("Tholi Prema", "Romance", 180));
        movies.add(new Movie("Fidaa", "Romantic Drama", 160));
        movies.add(new Movie("Dear Comrade", "Romantic Action Drama", 220));
    }

    // Display movies
    public static void displayMovies() {
        System.out.println("\n======= AVAILABLE MOVIES =======");

        for (int i = 0; i < movies.size(); i++) {
            Movie m = movies.get(i);
            System.out.println("\nn" + (i + 1) + ". " + m.getName());
            System.out.println("Genre: " + m.getGenre());
            System.out.println("Ticket Price: Rs. " + m.getPrice());
        }
    }

    // Display five show timings
    public static void displayShows() {
        System.out.println("\n======= SHOW TIMINGS =======");
        System.out.println("1. 09:00 AM");
        System.out.println("2. 12:00 PM");
        System.out.println("3. 03:00 PM");
        System.out.println("4. 06:00 PM");
        System.out.println("5. 09:00 PM");
    }

    // Read integer safely
    public static int readInt(String message) {
        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }

    // Book tickets
    public static void bookTickets() {
        displayMovies();

        int movieChoice = readInt("\nSelect a movie: ");

        if (movieChoice < 1 || movieChoice > movies.size()) {
            System.out.println("Invalid movie selection!");
            return;
        }

        Movie selectedMovie = movies.get(movieChoice - 1);

        displayShows();
        int showChoice = readInt("\nSelect show timing: ");

        if (showChoice < 1 || showChoice > 5) {
            System.out.println("Invalid show selection!");
            return;
        }

        int selectedShow = showChoice - 1;

        // Display available seats
        selectedMovie.displaySeats(selectedShow);

        System.out.print("\nEnter seats (example: A1,A2): ");
        String input = sc.nextLine().toUpperCase().replace(" ", "");
        String[] seatNames = input.split(",");

        ArrayList<Integer> selectedSeats = new ArrayList<>();

        // Validate selected seats
        for (String seatName : seatNames) {
            if (!seatName.matches("A([1-9]|10)")) {
                System.out.println("Invalid seat: " + seatName);
                return;
            }

            int seatNumber = Integer.parseInt(seatName.substring(1)) - 1;

            // Check duplicate seats
            if (selectedSeats.contains(seatNumber)) {
                System.out.println("Duplicate seat selected!");
                return;
            }

            // Check availability
            if (!selectedMovie.isSeatAvailable(selectedShow, seatNumber)) {
                System.out.println("Seat " + seatName + " is already booked!");
                return;
            }

            selectedSeats.add(seatNumber);
        }

        if (selectedSeats.isEmpty()) {
            System.out.println("Please select at least one seat!");
            return;
        }

        // Book selected seats
        for (int seat : selectedSeats) {
            selectedMovie.bookSeat(selectedShow, seat);
        }

        // Create booking
        Booking booking = new Booking(
                nextBookingId++,
                selectedMovie,
                selectedShow,
                selectedSeats);

        bookings.add(booking);

        System.out.println("\n***** BOOKING SUCCESSFUL! *****");
        booking.displayBooking();
    }

    // View booking history
    public static void viewBookings() {
        if (bookings.isEmpty()) {
            System.out.println("\nNo bookings found!");
            return;
        }

        System.out.println("\n======= BOOKING HISTORY =======");

        for (Booking booking : bookings) {
            booking.displayBooking();
        }
    }

    // Cancel booking
    public static void cancelBooking() {
        int id = readInt("\nEnter Booking ID to cancel: ");

        for (Booking booking : bookings) {
            if (booking.getBookingId() == id && booking.isActive()) {

                // Release booked seats
                for (int seat : booking.getBookedSeats()) {
                    booking.getMovie().releaseSeat(booking.getShow(), seat);
                }

                booking.cancel();
                System.out.println("\nBooking cancelled successfully!");
                return;
            }
        }

        System.out.println("Booking ID not found or already cancelled!");
    }

    // Main method
    public static void main(String[] args) {
        addMovies();

        System.out.println("======================================");
        System.out.println("      MOVIE TICKET BOOKING PLATFORM");
        System.out.println("======================================");

        while (true) {
            System.out.println("\n1. View Movies");
            System.out.println("2. View Show Timings");
            System.out.println("3. Book Tickets");
            System.out.println("4. View My Bookings");
            System.out.println("5. Cancel Booking");
            System.out.println("6. Exit");

            int choice = readInt("\nEnter your choice: ");

            switch (choice) {
                case 1:
                    displayMovies();
                    break;

                case 2:
                    displayShows();
                    break;

                case 3:
                    bookTickets();
                    break;

                case 4:
                    viewBookings();
                    break;

                case 5:
                    cancelBooking();
                    break;

                case 6:
                    System.out.println("\nThank you for using our platform!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
