import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Graphical user interface for the Campus Shuttle Seat Booking project.
 */
public class CampusShuttleBooking extends JFrame {
    private final JComboBox<Shuttle> routeSelector;
    private final JTextField nameField;
    private final JLabel remainingLabel;
    private final JLabel bookedLabel;
    private final DefaultListModel<String> passengerListModel;
    private final JList<String> passengerList;
    private final List<Shuttle> shuttles;

    private static final Color NAVY = new Color(24, 48, 78);
    private static final Color BLUE = new Color(39, 105, 170);
    private static final Color LIGHT = new Color(242, 246, 250);

    public CampusShuttleBooking() {
        setTitle("Campus Ride - Shuttle Booking");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(650, 570);
        setMinimumSize(new Dimension(580, 520));
        setLocationRelativeTo(null);

        // Sample shuttle trips. Change these values to match your campus.
        shuttles = new ArrayList<>();
        shuttles.add(new Shuttle("Medchal - IARE", "08:30 AM", 5));
        shuttles.add(new Shuttle("Dundigal - IARE", "09:00 AM", 4));
        shuttles.add(new Shuttle("Kompally - IARE", "09:30 AM", 6));

        JPanel page = new JPanel(new BorderLayout(18, 18));
        page.setBackground(LIGHT);
        page.setBorder(new EmptyBorder(22, 25, 22, 25));
        setContentPane(page);

        // Header
        JPanel header = new JPanel(new GridLayout(2, 1, 0, 5));
        header.setOpaque(false);

        JLabel title = new JLabel("CAMPUS RIDE");
        title.setForeground(NAVY);
        title.setFont(new Font("Arial", Font.BOLD, 27));

        JLabel subtitle = new JLabel("STUDENT SHUTTLE SEAT BOOKING SYSTEM");
        subtitle.setForeground(new Color(95, 110, 125));
        subtitle.setFont(new Font("Arial", Font.PLAIN, 12));

        header.add(title);
        header.add(subtitle);
        page.add(header, BorderLayout.NORTH);

        // Main content
        JPanel content = new JPanel(new BorderLayout(14, 14));
        content.setOpaque(false);
        page.add(content, BorderLayout.CENTER);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 228, 236)),
                new EmptyBorder(18, 18, 18, 18)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(7, 5, 7, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        routeSelector = new JComboBox<>(shuttles.toArray(new Shuttle[0]));
        nameField = new JTextField(18);
        remainingLabel = new JLabel();
        bookedLabel = new JLabel();

        addFormRow(form, gbc, 0, "Select route / departure:", routeSelector);
        addFormRow(form, gbc, 1, "Student name:", nameField);
        addFormRow(form, gbc, 2, "Remaining seats:", remainingLabel);
        addFormRow(form, gbc, 3, "Booked seats:", bookedLabel);

        JButton bookButton = new JButton("Book My Seat");
        styleButton(bookButton, BLUE);

        JButton cancelButton = new JButton("Cancel Selected Booking");
        styleButton(cancelButton, NAVY);

        JPanel buttons = new JPanel(new GridLayout(1, 2, 10, 0));
        buttons.setOpaque(false);
        buttons.add(bookButton);
        buttons.add(cancelButton);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(15, 5, 5, 5);
        form.add(buttons, gbc);

        content.add(form, BorderLayout.NORTH);

        // Passenger list
        passengerListModel = new DefaultListModel<>();
        passengerList = new JList<>(passengerListModel);
        passengerList.setFont(new Font("Arial", Font.PLAIN, 14));
        passengerList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane listScroll = new JScrollPane(passengerList);
        listScroll.setBorder(BorderFactory.createTitledBorder("Passenger List"));
        listScroll.setPreferredSize(new Dimension(400, 190));
        content.add(listScroll, BorderLayout.CENTER);

        JLabel note = new JLabel("Select a passenger from the list before cancelling a booking.");
        note.setForeground(new Color(90, 105, 120));
        note.setFont(new Font("Arial", Font.PLAIN, 11));
        content.add(note, BorderLayout.SOUTH);

        // Event handling
        routeSelector.addActionListener(event -> refreshDisplay());

        bookButton.addActionListener(event -> bookSelectedShuttle());

        cancelButton.addActionListener(event -> cancelSelectedBooking());

        refreshDisplay();
    }

    private void addFormRow(JPanel panel, GridBagConstraints gbc,
                            int row, String labelText, JComponent input) {
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0.4;

        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Arial", Font.BOLD, 13));
        panel.add(label, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.6;
        panel.add(input, gbc);
    }

    private void styleButton(JButton button, Color color) {
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setBorder(new EmptyBorder(11, 12, 11, 12));
        button.setOpaque(true);
    }

    private Shuttle getSelectedShuttle() {
        return (Shuttle) routeSelector.getSelectedItem();
    }

    private void bookSelectedShuttle() {
        Shuttle selected = getSelectedShuttle();
        String studentName = nameField.getText().trim();

        if (studentName.isEmpty()) {
            showMessage("Please enter the student's name.", "Missing name",
                    JOptionPane.WARNING_MESSAGE);
            nameField.requestFocus();
            return;
        }

        if (selected.getRemainingSeats() == 0) {
            showMessage("No seats available for this shuttle.",
                    "Shuttle full", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (selected.bookSeat(studentName)) {
            showMessage("Booking confirmed!\nStudent: " + studentName
                    + "\nRoute: " + selected.getRoute()
                    + "\nDeparture: " + selected.getDepartureTime(),
                    "Booking successful", JOptionPane.INFORMATION_MESSAGE);
            nameField.setText("");
        } else {
            showMessage("This student already has a booking on this shuttle.",
                    "Duplicate booking", JOptionPane.WARNING_MESSAGE);
        }

        refreshDisplay();
    }

    private void cancelSelectedBooking() {
        Shuttle selected = getSelectedShuttle();
        String passenger = passengerList.getSelectedValue();

        if (passenger == null) {
            showMessage("Please select a passenger from the list first.",
                    "No passenger selected", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (selected.cancelSeat(passenger)) {
            showMessage("Booking cancelled for: " + passenger,
                    "Cancellation successful", JOptionPane.INFORMATION_MESSAGE);
        }

        refreshDisplay();
    }

    private void refreshDisplay() {
        Shuttle selected = getSelectedShuttle();

        remainingLabel.setText(selected.getRemainingSeats()
                + " available out of " + selected.getTotalSeats());
        bookedLabel.setText(String.valueOf(selected.getBookedSeats()));

        passengerListModel.clear();
        for (String passenger : selected.getPassengers()) {
            passengerListModel.addElement(passenger);
        }
    }

    private void showMessage(String message, String title, int messageType) {
        JOptionPane.showMessageDialog(this, message, title, messageType);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CampusShuttleBooking app = new CampusShuttleBooking();
            app.setVisible(true);
        });
    }
}
