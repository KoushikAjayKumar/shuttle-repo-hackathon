import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents one shuttle trip.
 * This class stores the trip details and controls all seat bookings.
 */
public class Shuttle {
    private final String route;
    private final String departureTime;
    private final int totalSeats;
    private final List<String> passengers;

    public Shuttle(String route, String departureTime, int totalSeats) {
        if (totalSeats <= 0) {
            throw new IllegalArgumentException("Total seats must be greater than zero.");
        }

        this.route = route;
        this.departureTime = departureTime;
        this.totalSeats = totalSeats;
        this.passengers = new ArrayList<>();
    }

    public String getRoute() {
        return route;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public int getBookedSeats() {
        return passengers.size();
    }

    public int getRemainingSeats() {
        return totalSeats - passengers.size();
    }

    public List<String> getPassengers() {
        return Collections.unmodifiableList(passengers);
    }

    /**
     * Books one seat if seats are available and the name is not already booked.
     * Returns true when the booking succeeds.
     */
    public boolean bookSeat(String studentName) {
        String name = studentName.trim();

        if (name.isEmpty() || getRemainingSeats() == 0 || hasPassenger(name)) {
            return false;
        }

        passengers.add(name);
        return true;
    }

    /**
     * Cancels the booking belonging to the given student.
     * Returns true when a booking was found and removed.
     */
    public boolean cancelSeat(String studentName) {
        String name = studentName.trim();

        for (int i = 0; i < passengers.size(); i++) {
            if (passengers.get(i).equalsIgnoreCase(name)) {
                passengers.remove(i);
                return true;
            }
        }

        return false;
    }

    private boolean hasPassenger(String studentName) {
        for (String passenger : passengers) {
            if (passenger.equalsIgnoreCase(studentName)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return route + "  |  " + departureTime;
    }
}
