import javax.swing.*;
import java.awt.*;
import java.util.*;
import com.formdev.flatlaf.FlatClientProperties;

public class HotelApp {
    private JFrame frame;
    private JTextArea output;
    private java.util.List<Room> rooms = new ArrayList<>();
    private java.util.List<Customer> customers = new ArrayList<>();

    public HotelApp() {
        // Initialize rooms
        rooms.add(new Room(101, "Single"));
        rooms.add(new Room(102, "Double"));
        rooms.add(new Room(201, "Suite"));

        frame = new JFrame("🏨 Hotel Management System");
        frame.setSize(700, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout(10, 10));

        // Title
        JLabel title = new JLabel("Hotel Management System", SwingConstants.CENTER);
        title.putClientProperty(FlatClientProperties.STYLE, "font: bold 20; foreground: #0078D7;");
        frame.add(title, BorderLayout.NORTH);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setOpaque(false);

        JButton viewRoomsBtn = createStyledButton("View Rooms");
        JButton bookBtn = createStyledButton("Book Room");
        JButton customersBtn = createStyledButton("View Customers");
        JButton checkoutBtn = createStyledButton("Checkout");

        buttonPanel.add(viewRoomsBtn);
        buttonPanel.add(bookBtn);
        buttonPanel.add(customersBtn);
        buttonPanel.add(checkoutBtn);

        // Output area
        output = new JTextArea(15, 55);
        output.setEditable(false);
        output.setFont(new Font("Consolas", Font.PLAIN, 14));
        output.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JScrollPane scroll = new JScrollPane(output);

        // Gradient background
        JPanel centerPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                int width = getWidth();
                int height = getHeight();
                Color color1 = new Color(240, 248, 255);
                Color color2 = new Color(200, 230, 250);
                GradientPaint gp = new GradientPaint(0, 0, color1, 0, height, color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, width, height);
            }
        };
        centerPanel.setLayout(new BorderLayout());
        centerPanel.add(scroll, BorderLayout.CENTER);

        frame.add(buttonPanel, BorderLayout.CENTER);
        frame.add(centerPanel, BorderLayout.SOUTH);

        frame.setVisible(true);

        // Actions
        viewRoomsBtn.addActionListener(e -> viewRooms());
        bookBtn.addActionListener(e -> bookRoom());
        customersBtn.addActionListener(e -> viewCustomers());
        checkoutBtn.addActionListener(e -> checkoutRoom());
    }

    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.putClientProperty(FlatClientProperties.STYLE, """
            font: bold 14;
            background: #0078D7;
            foreground: white;
            borderWidth: 0;
            arc: 20;
            focusWidth: 2;
            hoverBackground: #005a9e;
        """);
        return btn;
    }

    private void viewRooms() {
        output.setText("--- Room List ---\n");
        for (Room r : rooms) {
            output.append(r + "\n");
        }
    }

    private void bookRoom() {
        String name = JOptionPane.showInputDialog(frame, "Enter Customer Name:");
        if (name == null || name.isEmpty()) return;

        String phone = JOptionPane.showInputDialog(frame, "Enter Phone:");
        if (phone == null || phone.isEmpty()) return;

        String roomStr = JOptionPane.showInputDialog(frame, "Enter Room Number:");
        if (roomStr == null || roomStr.isEmpty()) return;

        try {
            int roomNum = Integer.parseInt(roomStr);
            for (Room r : rooms) {
                if (r.getRoomNumber() == roomNum) {
                    if (!r.isBooked()) {
                        r.bookRoom();
                        customers.add(new Customer(name, phone, roomNum));
                        JOptionPane.showMessageDialog(frame, "✅ Room booked successfully!");
                    } else {
                        JOptionPane.showMessageDialog(frame, "❌ Room already booked!");
                    }
                    return;
                }
            }
            JOptionPane.showMessageDialog(frame, "Room not found!");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Invalid room number!");
        }
    }

    private void viewCustomers() {
        output.setText("--- Customers ---\n");
        if (customers.isEmpty()) {
            output.append("No customers found.\n");
        } else {
            for (Customer c : customers) {
                output.append(c + "\n");
            }
        }
    }

    private void checkoutRoom() {
        String roomStr = JOptionPane.showInputDialog(frame, "Enter Room Number to Checkout:");
        if (roomStr == null || roomStr.isEmpty()) return;

        try {
            int roomNum = Integer.parseInt(roomStr);
            for (Room r : rooms) {
                if (r.getRoomNumber() == roomNum && r.isBooked()) {
                    r.freeRoom();
                    customers.removeIf(c -> c.getRoomNumber() == roomNum);
                    JOptionPane.showMessageDialog(frame, "✅ Checkout successful!");
                    return;
                }
            }
            JOptionPane.showMessageDialog(frame, "Room not found or already free!");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Invalid room number!");
        }
    }
}
