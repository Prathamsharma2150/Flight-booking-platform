public class Flight {
    private static final int SEATS_PER_ROW = 6;
    private static final String LETTERS = "ABCDEF";

    private String flightId;
    private String source;
    private String destination;
    private String date;
    private double price;
    private int totalSeats;
    private int availableSeats;
    private boolean[] booked;   // booked[i] is true if that seat is taken

    public Flight(String flightId, String source, String destination,
                  String date, double price, int totalSeats) {
        this.flightId = flightId;
        this.source = source;
        this.destination = destination;
        this.date = date;
        this.price = price;
        // round up to full rows of 6 seats (A-F)
        this.totalSeats = ((totalSeats + SEATS_PER_ROW - 1) / SEATS_PER_ROW) * SEATS_PER_ROW;
        this.availableSeats = this.totalSeats;
        this.booked = new boolean[this.totalSeats];
    }

    public String getFlightId() { return flightId; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public String getDate() { return date; }
    public double getPrice() { return price; }
    public int getTotalSeats() { return totalSeats; }
    public int getAvailableSeats() { return availableSeats; }

    // Converts a seat label like "3C" into an array index, or -1 if it doesn't exist
    private int indexOf(String seat) {
        if (seat == null || !seat.matches("[0-9]{1,3}[A-F]")) return -1;
        int row = Integer.parseInt(seat.substring(0, seat.length() - 1));
        int col = LETTERS.indexOf(seat.charAt(seat.length() - 1));
        int index = (row - 1) * SEATS_PER_ROW + col;
        if (row < 1 || index >= totalSeats) return -1;
        return index;
    }

    public boolean isValidSeat(String seat) {
        return indexOf(seat) >= 0;
    }

    public boolean isSeatBooked(String seat) {
        int i = indexOf(seat);
        return i >= 0 && booked[i];
    }

    public void bookSeat(String seat) {
        int i = indexOf(seat);
        if (i >= 0 && !booked[i]) {
            booked[i] = true;
            availableSeats--;
        }
    }

    public void releaseSeat(String seat) {
        int i = indexOf(seat);
        if (i >= 0 && booked[i]) {
            booked[i] = false;
            availableSeats++;
        }
    }

    public void showSeatMap() {
        System.out.println("\nSeat map for " + flightId + " (" + source + " -> " + destination + ")  [XX = booked]");
        System.out.println("          A     B     C        D     E     F");
        int rows = totalSeats / SEATS_PER_ROW;
        for (int r = 0; r < rows; r++) {
            StringBuilder sb = new StringBuilder(String.format("Row %-3d ", r + 1));
            for (int c = 0; c < SEATS_PER_ROW; c++) {
                String label = (r + 1) + "" + LETTERS.charAt(c);
                sb.append(String.format("%-5s ", booked[r * SEATS_PER_ROW + c] ? "XX" : label));
                if (c == 2) sb.append("   ");   // aisle
            }
            System.out.println(sb.toString());
        }
    }

    @Override
    public String toString() {
        return String.format("%-7s %-10s -> %-10s %-11s Rs.%-8.2f Seats: %d/%d",
                flightId, source, destination, date, price, availableSeats, totalSeats);
    }
}