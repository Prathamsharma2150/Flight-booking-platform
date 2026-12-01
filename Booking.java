import java.util.ArrayList;
import java.util.List;

public class Booking {
    private int bookingId;
    private Passenger passenger;
    private Flight flight;
    private List<String> seatNumbers;
    private boolean cancelled;

    public Booking(int bookingId, Passenger passenger, Flight flight, List<String> seatNumbers) {
        this.bookingId = bookingId;
        this.passenger = passenger;
        this.flight = flight;
        this.seatNumbers = new ArrayList<>(seatNumbers);
        this.cancelled = false;
    }

    public int getBookingId() { return bookingId; }
    public Passenger getPassenger() { return passenger; }
    public Flight getFlight() { return flight; }
    public List<String> getSeatNumbers() { return seatNumbers; }
    public int getSeatsBooked() { return seatNumbers.size(); }
    public boolean isCancelled() { return cancelled; }
    public void cancel() { this.cancelled = true; }

    public double getTotalAmount() {
        return getSeatsBooked() * flight.getPrice();
    }

    @Override
    public String toString() {
        return "Booking #" + bookingId
                + " | " + passenger.getName()
                + " | " + flight.getFlightId() + " " + flight.getSource() + " -> " + flight.getDestination()
                + " | " + flight.getDate()
                + " | Seats: " + String.join(", ", seatNumbers)
                + " | Total: Rs." + String.format("%.2f", getTotalAmount())
                + " | " + (cancelled ? "CANCELLED" : "CONFIRMED");
    }
}