import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BookingGui extends JFrame {
    private Airline airline;
    private JTextArea flightListArea;
    private JTextField passengerNameField, flightIdField;
    private JTextArea outputArea;

    public BookingGui(Airline airline) {
        this.airline = airline;

        setTitle("Airline Booking System - " + airline.getName());
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Flight List Panel
        JPanel flightPanel = new JPanel(new BorderLayout());
        flightPanel.setBorder(BorderFactory.createTitledBorder("Available Flights"));
        flightListArea = new JTextArea(10, 40);
        flightListArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(flightListArea);
        flightPanel.add(scrollPane, BorderLayout.CENTER);
        add(flightPanel, BorderLayout.NORTH);

        // Booking Panel
        JPanel bookingPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        bookingPanel.setBorder(BorderFactory.createTitledBorder("Book a Ticket"));

        bookingPanel.add(new JLabel("Passenger Name:"));
        passengerNameField = new JTextField();
        bookingPanel.add(passengerNameField);

        bookingPanel.add(new JLabel("Flight ID:"));
        flightIdField = new JTextField();
        bookingPanel.add(flightIdField);

        JButton bookButton = new JButton("Book Flight");
        bookingPanel.add(bookButton);

        JButton refreshButton = new JButton("Refresh Flights");
        bookingPanel.add(refreshButton);

        add(bookingPanel, BorderLayout.CENTER);

        // Output Panel
        JPanel outputPanel = new JPanel(new BorderLayout());
        outputPanel.setBorder(BorderFactory.createTitledBorder("Output"));
        outputArea = new JTextArea(5, 40);
        outputArea.setEditable(false);
        outputPanel.add(new JScrollPane(outputArea), BorderLayout.CENTER);
        add(outputPanel, BorderLayout.SOUTH);

        // Show Flights initially
        showFlights();

        // Button Actions
        bookButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String passengerName = passengerNameField.getText().trim();
                String flightId = flightIdField.getText().trim();

                if (passengerName.isEmpty() || flightId.isEmpty()) {
                    outputArea.setText("⚠ Please enter both Passenger Name and Flight ID.");
                    return;
                }

                Flight flight = airline.findFlight(flightId);
                if (flight != null) {
                    Passenger passenger = new Passenger(passengerName);
                    Reservation reservation = new Reservation(passenger, flight);
                    if (flight.bookSeat()) {
                        outputArea.setText("✅ Booking Successful!\n" + reservation);
                        showFlights();
                    } else {
                        outputArea.setText("❌ Sorry, flight is full!");
                    }
                } else {
                    outputArea.setText("❌ Flight not found!");
                }
            }
        });

        refreshButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                showFlights();
            }
        });

        setVisible(true);
    }

    private void showFlights() {
        StringBuilder sb = new StringBuilder();
        for (Flight f : airline.getFlights()) {
            sb.append(f.toString()).append("\n");
        }
        flightListArea.setText(sb.toString());
    }
}

