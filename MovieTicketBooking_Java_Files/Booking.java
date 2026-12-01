import java.util.ArrayList;

public class Booking {

    private int bookingId;
    private Movie movie;
    private int show;
    private ArrayList<Integer> bookedSeats;
    private double totalAmount;
    private boolean active;

    public Booking(int bookingId, Movie movie, int show,
            ArrayList<Integer> bookedSeats) {

        this.bookingId = bookingId;
        this.movie = movie;
        this.show = show;
        this.bookedSeats = new ArrayList<>(bookedSeats);
        this.totalAmount = movie.getPrice() * bookedSeats.size();
        this.active = true;
    }

    public int getBookingId() {
        return bookingId;
    }

    public Movie getMovie() {
        return movie;
    }

    public int getShow() {
        return show;
    }

    public ArrayList<Integer> getBookedSeats() {
        return bookedSeats;
    }

    public boolean isActive() {
        return active;
    }

    public void cancel() {
        active = false;
    }

    // Show timings
    public static String getShowTime(int show) {
        String[] timings = {
                "09:00 AM",
                "12:00 PM",
                "03:00 PM",
                "06:00 PM",
                "09:00 PM"
        };

        return timings[show];
    }

    // Display booking details
    public void displayBooking() {
        System.out.println("\nBooking ID: " + bookingId);
        System.out.println("Movie: " + movie.getName());
        System.out.println("Show Time: " + getShowTime(show));

        System.out.print("Seats: ");
        for (int seat : bookedSeats) {
            System.out.print("A" + (seat + 1) + " ");
        }

        System.out.println("\nTotal Amount: Rs. " + totalAmount);
        System.out.println("Status: " + (active ? "Confirmed" : "Cancelled"));
    }
}
