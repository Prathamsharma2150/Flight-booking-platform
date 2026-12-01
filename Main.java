import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        BookingSystem system = new BookingSystem();
        System.out.println("=== Welcome to Flight Booking Platform ===");

        while (true) {
            System.out.println("\n1. View all flights");
            System.out.println("2. Search flights");
            System.out.println("3. View seat map of a flight");
            System.out.println("4. Book a ticket");
            System.out.println("5. Cancel a booking");
            System.out.println("6. View my bookings");
            System.out.println("7. Exit");
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    system.showAllFlights();
                    break;
                case 2:
                    searchFlow(system);
                    break;
                case 3:
                    System.out.print("Enter flight ID: ");
                    Flight f = system.findFlightById(sc.nextLine().trim());
                    if (f == null) {
                        System.out.println("Flight not found.");
                    } else {
                        f.showSeatMap();
                    }
                    break;
                case 4:
                    bookFlow(system);
                    break;
                case 5:
                    int id = readInt("Enter booking ID to cancel: ");
                    if (system.cancelBooking(id)) {
                        System.out.println("Booking cancelled. Seats have been released.");
                    }
                    break;
                case 6:
                    system.viewBookingsByPhone(readPhone("Enter your phone number: "));
                    break;
                case 7:
                    System.out.println("Thank you for using Flight Booking Platform. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Please enter 1-7.");
            }
        }
    }

    private static void searchFlow(BookingSystem system) {
        System.out.print("From: ");
        String from = sc.nextLine().trim();
        System.out.print("To: ");
        String to = sc.nextLine().trim();
        List<Flight> results = system.searchFlights(from, to);
        if (results.isEmpty()) {
            System.out.println("No flights found for this route.");
        } else {
            System.out.println("\n--- Search Results ---");
            for (Flight f : results) System.out.println(f);
        }
    }

    private static void bookFlow(BookingSystem system) {
        system.showAllFlights();
        System.out.print("\nEnter flight ID to book: ");
        Flight flight = system.findFlightById(sc.nextLine().trim());
        if (flight == null) {
            System.out.println("Flight not found.");
            return;
        }

        System.out.print("Passenger name: ");
        String name = sc.nextLine().trim();
        int age = readInt("Age: ");
        String phone = readPhone("Phone number (10 digits): ");
        int seats = readInt("Number of seats: ");

        if (name.isEmpty() || age <= 0) {
            System.out.println("Invalid passenger details. Booking aborted.");
            return;
        }
        if (seats <= 0) {
            System.out.println("Number of seats must be at least 1.");
            return;
        }
        if (seats > flight.getAvailableSeats()) {
            System.out.println("Not enough seats. Only " + flight.getAvailableSeats() + " left.");
            return;
        }

        flight.showSeatMap();
        List<String> chosen = new ArrayList<>();
        for (int i = 1; i <= seats; i++) {
            chosen.add(readSeat(flight, chosen, "Choose seat " + i + " of " + seats + " (e.g. 3C): "));
        }

        Booking booking = system.bookTicket(flight, new Passenger(name, age, phone), chosen);
        if (booking != null) {
            System.out.println("\nBooking successful!");
            System.out.println(booking);
        }
    }

    // Keeps asking until the seat exists, is free, and wasn't already picked in this booking
    private static String readSeat(Flight flight, List<String> alreadyChosen, String prompt) {
        while (true) {
            System.out.print(prompt);
            String seat = sc.nextLine().trim().toUpperCase();
            if (!flight.isValidSeat(seat)) {
                System.out.println("That seat doesn't exist. Use a row number and letter A-F, like 3C.");
            } else if (flight.isSeatBooked(seat)) {
                System.out.println("Seat " + seat + " is already booked. Pick another.");
            } else if (alreadyChosen.contains(seat)) {
                System.out.println("You already selected " + seat + ". Pick another.");
            } else {
                return seat;
            }
        }
    }

    private static String readPhone(String prompt) {
        while (true) {
            System.out.print(prompt);
            // allow spaces or dashes while typing, e.g. 98765 43210
            String phone = sc.nextLine().replaceAll("[\\s-]", "");
            if (Passenger.isValidPhone(phone)) {
                return phone;
            }
            System.out.println("Invalid phone number. Enter 10 digits starting with 6, 7, 8 or 9.");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}