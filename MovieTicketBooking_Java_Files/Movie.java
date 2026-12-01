public class Movie {

    private String name;
    private String genre;
    private double price;

    // 5 shows and 10 seats for each show
    private boolean[][] seats = new boolean[5][10];

    public Movie(String name, String genre, double price) {
        this.name = name;
        this.genre = genre;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public String getGenre() {
        return genre;
    }

    public double getPrice() {
        return price;
    }

    // Check seat availability
    public boolean isSeatAvailable(int show, int seat) {
        return !seats[show][seat];
    }

    // Book a seat
    public void bookSeat(int show, int seat) {
        seats[show][seat] = true;
    }

    // Release seat after cancellation
    public void releaseSeat(int show, int seat) {
        seats[show][seat] = false;
    }

    // Display available seats
    public void displaySeats(int show) {
        System.out.println("\nAvailable Seats:");

        for (int i = 0; i < 10; i++) {
            if (!seats[show][i]) {
                System.out.print("A" + (i + 1) + "  ");
            }
        }

        System.out.println();
    }
}
