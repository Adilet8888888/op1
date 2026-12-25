public class Cinema {
    private final MovieTicket[] tickets;
    private int count;

    public Cinema(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }

        tickets = new MovieTicket[capacity];
        count = 0;
    }

    public boolean addTicket(MovieTicket ticket) {
        if (ticket == null) {
            throw new IllegalArgumentException("Ticket cannot be null.");
        }

        if (count == tickets.length || findById(ticket.getId()) != null) {
            return false;
        }

        tickets[count] = ticket;
        count++;
        return true;
    }

    private int indexOfId(int id) {
        for (int i = 0; i < count; i++) {
            if (tickets[i].getId() == id) {
                return i;
            }
        }

        return -1;
    }

    public MovieTicket findById(int id) {
        int index = indexOfId(id);

        if (index == -1) {
            return null;
        }

        return tickets[index];
    }

    public boolean removeById(int id) {
        int index = indexOfId(id);

        if (index == -1) {
            return false;
        }

        for (int i = index; i < count - 1; i++) {
            tickets[i] = tickets[i + 1];
        }

        count--;
        tickets[count] = null;
        return true;
    }

    public double averagePrice() {
        if (count == 0) {
            return 0.0;
        }

        double total = 0;

        for (int i = 0; i < count; i++) {
            total += tickets[i].getPrice();
        }

        return total / count;
    }

    public int countAvailable() {
        int available = 0;

        for (int i = 0; i < count; i++) {
            if (tickets[i].isAvailable()) {
                available++;
            }
        }

        return available;
    }

    public void printAll() {
        if (count == 0) {
            System.out.println("No tickets.");
            return;
        }

        for (int i = 0; i < count; i++) {
            System.out.println(tickets[i]);
        }
    }
}