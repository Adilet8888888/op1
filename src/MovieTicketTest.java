public class MovieTicketTest {

    private static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS: " : "FAIL: ") + name);
    }

    public static void main(String[] args) {

        MovieTicket first = new MovieTicket("Dune", 15, 3000);
        MovieTicket second = new MovieTicket("Interstellar", 10);

        Cinema cinema = new Cinema(2);

        System.out.println("=== Normal cases ===");

        check("Title is saved",
                first.getMovieTitle().equals("Dune"));

        check("Default price is 2500",
                second.getPrice() == 2500);

        check("IDs are consecutive",
                second.getId() == first.getId() + 1);

        check("First ticket added",
                cinema.addTicket(first));

        check("Second ticket added",
                cinema.addTicket(second));

        check("Search finds the right ticket",
                cinema.findById(second.getId()) == second);

        check("Booking works",
                first.book() && first.isBooked());

        check("One ticket is available",
                cinema.countAvailable() == 1);

        check("Double booking is blocked",
                !first.book());

        check("Cancellation works",
                first.cancelBooking() && first.isAvailable());

        second.applyDiscount(20);

        check("20% discount gives 2000",
                second.getPrice() == 2000);

        check("Average price is 2500",
                cinema.averagePrice() == 2500);

        System.out.println("\n=== Boundary cases ===");

        MovieTicket extra = new MovieTicket("Arrival", 1, 1000);

        check("Seat 1 is accepted",
                extra.getSeatNumber() == 1);

        extra.applyDiscount(0);

        check("0% discount keeps the price",
                extra.getPrice() == 1000);

        check("Full cinema rejects another ticket",
                !cinema.addTicket(extra));

        check("First ticket removed",
                cinema.removeById(first.getId()));

        check("Removed ticket is not found",
                cinema.findById(first.getId()) == null);

        check("Other ticket is still found",
                cinema.findById(second.getId()) == second);

        check("Freed space can be reused",
                cinema.addTicket(extra));

        Cinema empty = new Cinema(1);

        check("Empty average is zero",
                empty.averagePrice() == 0);

        check("Cannot remove from empty cinema",
                !empty.removeById(first.getId()));

        System.out.println("\n=== Invalid cases ===");

        try {
            new MovieTicket("   ", 5);
            check("Blank title rejected", false);
        } catch (IllegalArgumentException e) {
            check("Blank title rejected", true);
        }

        try {
            new MovieTicket("Dune", 0);
            check("Seat 0 rejected", false);
        } catch (IllegalArgumentException e) {
            check("Seat 0 rejected", true);
        }

        try {
            first.setPrice(-500);
            check("Negative price rejected and old price kept", false);
        } catch (IllegalArgumentException e) {
            check("Negative price rejected and old price kept",
                    first.getPrice() == 3000);
        }

        try {
            second.applyDiscount(100);
            check("100% discount rejected", false);
        } catch (IllegalArgumentException e) {
            check("100% discount rejected", true);
        }

        try {
            new Cinema(0);
            check("Zero capacity rejected", false);
        } catch (IllegalArgumentException e) {
            check("Zero capacity rejected", true);
        }
    }
}