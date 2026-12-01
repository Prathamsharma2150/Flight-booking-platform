import java.util.ArrayList;
import java.util.List;

public class BookingSystem {
    private List<Flight> flights = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();
    private int nextBookingId = 1001;

    public BookingSystem() {
        // Sample flights
        flights.add(new Flight("AI101", "Delhi", "Mumbai", "2026-12-15", 5500, 60));
        flights.add(new Flight("AI202", "Delhi", "Bangalore", "2026-12-16", 7200, 48));
        flights.add(new Flight("6E303", "Mumbai", "Chennai", "2026-12-17", 4800, 42));
        flights.add(new Flight("SG404", "Amritsar", "Delhi", "2026-12-18", 3500, 30));
        flights.add(new Flight("UK505", "Kolkata", "Delhi", "2026-12-19", 6100, 48));
    }

    public void showAllFlights() {
        System.out.println("\n--- Available Flights ---");
        for (Flight f : flights) {
            System.out.println(f);
        }
    }

    public List<Flight> searchFlights(String source, String destination) {
        List<Flight> result = new ArrayList<>();
        for (Flight f : flights) {
            if (f.getSource().equalsIgnoreCase(source)
                    && f.getDestination().equalsIgnoreCase(destination)) {
                result.add(f);
            }
        }
        return result;
    }

    public Flight findFlightById(String id) {
        for (Flight f : flights) {
            if (f.getFlightId().equalsIgnoreCase(id)) return f;
        }
        return null;
    }

    public Booking bookTicket(Flight flight, Passenger passenger, List<String> seats) {
        if (seats.isEmpty()) {
            System.out.println("Please choose at least one seat.");
            return null;
        }
        // validate every seat before booking any of them
        for (int i = 0; i < seats.size(); i++) {
            String seat = seats.get(i);
            if (!flight.isValidSeat(seat)) {
                System.out.println("Seat " + seat + " does not exist on this flight.");
                return null;
            }
            if (flight.isSeatBooked(seat)) {
                System.out.println("Seat " + seat + " is already booked.");
                return null;
            }
            if (seats.indexOf(seat) != i) {
                System.out.println("Seat " + seat + " was selected more than once.");
                return null;
            }
        }
        for (String seat : seats) {
            flight.bookSeat(seat);
        }
        Booking booking = new Booking(nextBookingId++, passenger, flight, seats);
        bookings.add(booking);
        return booking;
    }

    public boolean cancelBooking(int bookingId) {
        for (Booking b : bookings) {
            if (b.getBookingId() == bookingId) {
                if (b.isCancelled()) {
                    System.out.println("This booking is already cancelled.");
                    return false;
                }
                b.cancel();
                for (String seat : b.getSeatNumbers()) {
                    b.getFlight().releaseSeat(seat);
                }
                return true;
            }
        }
        System.out.println("Booking ID not found.");
        return false;
    }

    public void viewBookingsByPhone(String phone) {
        boolean found = false;
        System.out.println("\n--- Your Bookings ---");
        for (Booking b : bookings) {
            if (b.getPassenger().getPhone().equals(phone)) {
                System.out.println(b);
                found = true;
            }
        }
        if (!found) System.out.println("No bookings found for this phone number.");
    }
}