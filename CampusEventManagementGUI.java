import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

class Event {
    String name, date, venue, description;

    Event(String name, String date, String venue, String description) {
        this.name = name;
        this.date = date;
        this.venue = venue;
        this.description = description;
    }

    @Override
    public String toString() {
        return name + " | " + date + " | " + venue + " | " + description;
    }
}

class Participant {
    String name, email, eventName;

    Participant(String name, String email, String eventName) {
        this.name = name;
        this.email = email;
        this.eventName = eventName;
    }

    @Override
    public String toString() {
        return name + " | " + email + " | " + eventName;
    }
}

public class CampusEventManagementGUI {
    static ArrayList<Event> events = new ArrayList<>();
    static ArrayList<Participant> participants = new ArrayList<>();

    public static void main(String[] args) {
        // Preload some events
        events.add(new Event("Tech Conference", "2025-09-10", "Auditorium", "Tech talks and workshops"));
        events.add(new Event("Music Fest", "2025-10-05", "Open Ground", "Live music performances"));
        events.add(new Event("Annual Meetup", "2025-11-15", "Conference Hall", "Networking and fun"));

        SwingUtilities.invokeLater(() -> createGUI());
    }

    private static void createGUI() {
        JFrame frame = new JFrame("Campus Event Management");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 500);
        frame.setLayout(new BorderLayout());

        JTextArea displayArea = new JTextArea();
        displayArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(displayArea);
        frame.add(scrollPane, BorderLayout.CENTER);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 2, 10, 10));

        JButton btnCreateEvent = new JButton("Create Event");
        JButton btnListEvents = new JButton("List Events");
        JButton btnRegisterParticipant = new JButton("Register Participant");
        JButton btnViewParticipants = new JButton("View Participants");
        JButton btnCancelRegistration = new JButton("Cancel Registration");
        JButton btnDeleteEvent = new JButton("Delete Event");
        JButton btnExit = new JButton("Exit");

        panel.add(btnCreateEvent);
        panel.add(btnListEvents);
        panel.add(btnRegisterParticipant);
        panel.add(btnViewParticipants);
        panel.add(btnCancelRegistration);
        panel.add(btnDeleteEvent);
        panel.add(btnExit);

        frame.add(panel, BorderLayout.SOUTH);

        // Button Actions
        btnCreateEvent.addActionListener(e -> {
            String name = JOptionPane.showInputDialog(frame, "Event Name:");
            String date = JOptionPane.showInputDialog(frame, "Event Date (YYYY-MM-DD):");
            String venue = JOptionPane.showInputDialog(frame, "Venue:");
            String desc = JOptionPane.showInputDialog(frame, "Description:");
            if (name != null && date != null && venue != null && desc != null) {
                events.add(new Event(name, date, venue, desc));
                displayArea.append("Event created: " + name + "\n");
            }
        });

        btnListEvents.addActionListener(e -> {
            displayArea.append("\n--- List of Events ---\n");
            for (Event ev : events) displayArea.append(ev.toString() + "\n");
        });

        btnRegisterParticipant.addActionListener(e -> {
            String pname = JOptionPane.showInputDialog(frame, "Participant Name:");
            String email = JOptionPane.showInputDialog(frame, "Participant Email:");
            String[] eventNames = events.stream().map(ev -> ev.name).toArray(String[]::new);
            String ename = (String) JOptionPane.showInputDialog(frame, "Select Event:", 
                    "Event Selection", JOptionPane.PLAIN_MESSAGE, null, eventNames, eventNames[0]);
            if (pname != null && email != null && ename != null) {
                participants.add(new Participant(pname, email, ename));
                displayArea.append("Participant registered: " + pname + " -> " + ename + "\n");
            }
        });

        btnViewParticipants.addActionListener(e -> {
            displayArea.append("\n--- Registered Participants ---\n");
            for (Participant p : participants) displayArea.append(p.toString() + "\n");
        });

        btnCancelRegistration.addActionListener(e -> {
            String[] participantNames = participants.stream().map(p -> p.name + " (" + p.eventName + ")").toArray(String[]::new);
            String selection = (String) JOptionPane.showInputDialog(frame, "Select Participant to Cancel:", 
                    "Cancel Registration", JOptionPane.PLAIN_MESSAGE, null, participantNames, participantNames[0]);
            if (selection != null) {
                participants.removeIf(p -> (p.name + " (" + p.eventName + ")").equals(selection));
                displayArea.append("Registration cancelled: " + selection + "\n");
            }
        });

        btnDeleteEvent.addActionListener(e -> {
            String[] eventNames = events.stream().map(ev -> ev.name).toArray(String[]::new);
            String selection = (String) JOptionPane.showInputDialog(frame, "Select Event to Delete:", 
                    "Delete Event", JOptionPane.PLAIN_MESSAGE, null, eventNames, eventNames[0]);
            if (selection != null) {
                events.removeIf(ev -> ev.name.equals(selection));
                participants.removeIf(p -> p.eventName.equals(selection));
                displayArea.append("Event deleted: " + selection + "\n");
            }
        });

        btnExit.addActionListener(e -> System.exit(0));

        frame.setVisible(true);
    }
}
