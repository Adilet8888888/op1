public final class MovieTicket {
    private static int nextId = 1;
    private static final double DEFAULT_PRICE = 2500.0;

    private final int id;
    private final String movieTitle;
    private final int seatNumber;
    private double price;
    private boolean booked;

    public MovieTicket(String movieTitle, int seatNumber, double price) {
        if (movieTitle == null || movieTitle.trim().isEmpty()) {
            throw new IllegalArgumentException("Movie title cannot be empty.");
        }

        if (seatNumber < 1) {
            throw new IllegalArgumentException("Seat number must be positive.");
        }

        this.movieTitle = movieTitle.trim();
        this.seatNumber = seatNumber;
        setPrice(price);
        this.booked = false;
        this.id = nextId++;
    }

    public MovieTicket(String movieTitle, int seatNumber) {
        this(movieTitle, seatNumber, DEFAULT_PRICE);
    }

    public int getId() {
        return id;
    }

    public String getMovieTitle() {
        return movieTitle;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public double getPrice() {
        return price;
    }

    public boolean isBooked() {
        return booked;
    }

    public void setPrice(double price) {
        if (!Double.isFinite(price) || price <= 0) {
            throw new IllegalArgumentException("Price must be a positive finite number.");
        }

        this.price = price;
    }

    public boolean book() {
        if (booked) {
            return false;
        }

        booked = true;
        return true;
    }

    public boolean cancelBooking() {
        if (!booked) {
            return false;
        }

        booked = false;
        return true;
    }

    public boolean isAvailable() {
        return !booked;
    }

    public void applyDiscount(int percent) {
        if (percent < 0 || percent >= 100) {
            throw new IllegalArgumentException("Discount must be from 0 to 99 percent.");
        }

        setPrice(price * ((100 - percent) / 100.0));
    }

    @Override
    public String toString() {
        String status = booked ? "Booked" : "Available";

        return "ID " + id + " | " + movieTitle + " | Seat " + seatNumber
                + " | " + price + " KZT | " + status;
    }
}