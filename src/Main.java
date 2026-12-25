public class Main {
    public static void main(String[] args) {

        Cinema cinema = new Cinema(3);

        MovieTicket first = new MovieTicket("Dune", 15, 3000);
        MovieTicket second = new MovieTicket("Interstellar", 10);
        MovieTicket third = new MovieTicket("Inception", 5, 1800);

        System.out.println("=== 1. Empty cinema ===");

        cinema.printAll();

        System.out.println("Average price: " + cinema.averagePrice() + " KZT");

        System.out.println("\n=== 2. Adding tickets ===");

        System.out.println("Added Dune: " + cinema.addTicket(first));
        System.out.println("Added Interstellar: " + cinema.addTicket(second));
        System.out.println("Added Inception: " + cinema.addTicket(third));

        MovieTicket extra = new MovieTicket("Arrival", 7);

        System.out.println("Added to a full cinema: " + cinema.addTicket(extra));

        cinema.printAll();

        System.out.println("\n=== 3. Booking ===");

        System.out.println("Movie: " + first.getMovieTitle()
                + ", seat: " + first.getSeatNumber());

        System.out.println("Booking successful: " + first.book());
        System.out.println("Booked: " + first.isBooked());
        System.out.println("Second booking successful: " + first.book());
        System.out.println("Available tickets: " + cinema.countAvailable());
        System.out.println("Cancellation successful: " + first.cancelBooking());
        System.out.println("Available again: " + first.isAvailable());

        System.out.println("\n=== 4. Prices ===");

        second.applyDiscount(20);

        System.out.println("Interstellar after 20% off: "
                + second.getPrice() + " KZT");

        third.setPrice(2200);

        System.out.println("New Inception price: " + third.getPrice() + " KZT");
        System.out.println("Average price: " + cinema.averagePrice() + " KZT");

        System.out.println("\n=== 5. Search and removal ===");

        int id = second.getId();

        System.out.println("Found: " + cinema.findById(id));
        System.out.println("Removed ID " + id + ": " + cinema.removeById(id));
        System.out.println("Still in cinema: " + (cinema.findById(id) != null));

        System.out.println("\n=== 6. Validation ===");

        try {
            first.setPrice(-500);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        System.out.println("Remaining tickets:");

        cinema.printAll();
    }
}