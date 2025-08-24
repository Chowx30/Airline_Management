import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Airline airline = new Airline("SkyWings");
            airline.addFlight(new Flight("F101", "Dhaka", "Dubai", 50));
            airline.addFlight(new Flight("F102", "Dhaka", "Singapore", 40));
            airline.addFlight(new Flight("F103", "Dhaka", "London", 60));

            new BookingGui(airline);
        });
    }
}
