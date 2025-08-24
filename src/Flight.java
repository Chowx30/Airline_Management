public class Flight {
    private String flightId;
    private String origin;
    private String destination;
    private int totalSeats;
    private int bookedSeats;

    public Flight(String flightId, String origin, String destination, int totalSeats) {
        this.flightId = flightId;
        this.origin = origin;
        this.destination = destination;
        this.totalSeats = totalSeats;
        this.bookedSeats = 0;
    }

    public String getFlightId() {
        return flightId;
    }

    public boolean bookSeat() {
        if (bookedSeats < totalSeats) {
            bookedSeats++;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return flightId + " | " + origin + " → " + destination +
                " | Seats: " + (totalSeats - bookedSeats) + " available";
    }
}

