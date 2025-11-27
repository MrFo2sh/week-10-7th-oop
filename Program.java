import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class Program extends JFrame {
    private ArrayList<Vehicle> vehicleList;
    private JTextArea displayArea;
    private JTextField brandField, yearField;
    private JComboBox<String> vehicleTypeCombo;

    public Program() {
        vehicleList = new ArrayList<>();
        
        // Set up the frame
        setTitle("Vehicle Management System");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Create input panel
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add Vehicle"));
        
        inputPanel.add(new JLabel("Vehicle Type:"));
        vehicleTypeCombo = new JComboBox<>(new String[]{"Vehicle", "Car", "Motorcycle", "Bicycle"});
        inputPanel.add(vehicleTypeCombo);
        
        inputPanel.add(new JLabel("Brand:"));
        brandField = new JTextField();
        inputPanel.add(brandField);
        
        inputPanel.add(new JLabel("Year:"));
        yearField = new JTextField();
        inputPanel.add(yearField);
        
        JButton addButton = new JButton("Add Vehicle");
        addButton.addActionListener(e -> addVehicle());
        inputPanel.add(addButton);
        
        JButton clearButton = new JButton("Clear Display");
        clearButton.addActionListener(e -> displayArea.setText(""));
        inputPanel.add(clearButton);

        // Create button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton startAllButton = new JButton("Start All Vehicles");
        startAllButton.addActionListener(e -> startAllVehicles());
        
        JButton showAllButton = new JButton("Show All Vehicles");
        showAllButton.addActionListener(e -> showAllVehicles());
        
        JButton loadSampleButton = new JButton("Load Sample Data");
        loadSampleButton.addActionListener(e -> loadSampleData());
        
        buttonPanel.add(startAllButton);
        buttonPanel.add(showAllButton);
        buttonPanel.add(loadSampleButton);

        // Create display area
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Output"));

        // Add components to frame
        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void addVehicle() {
        try {
            String brand = brandField.getText().trim();
            int year = Integer.parseInt(yearField.getText().trim());
            String type = (String) vehicleTypeCombo.getSelectedItem();

            if (brand.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a brand name.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Vehicle vehicle = null;
            switch (type) {
                case "Car":
                    vehicle = new Car(brand, year);
                    break;
                case "Motorcycle":
                    vehicle = new Motorcycle(brand, year);
                    break;
                case "Bicycle":
                    vehicle = new Bicycle(brand, year);
                    break;
                default:
                    vehicle = new Vehicle(brand, year);
                    break;
            }

            vehicleList.add(vehicle);
            displayArea.append(type + " added: " + brand + " (" + year + ")\n");
            
            // Clear input fields
            brandField.setText("");
            yearField.setText("");
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid year.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void startAllVehicles() {
        if (vehicleList.isEmpty()) {
            displayArea.append("No vehicles in the list.\n");
            return;
        }
        
        displayArea.append("\n=== Starting All Vehicles ===\n");
        for (Vehicle v : vehicleList) {
            String output = captureStartMessage(v);
            displayArea.append(output + "\n");
        }
        displayArea.append("\n");
    }

    private void showAllVehicles() {
        if (vehicleList.isEmpty()) {
            displayArea.append("No vehicles in the list.\n");
            return;
        }
        
        displayArea.append("\n=== Vehicle Information ===\n");
        for (Vehicle v : vehicleList) {
            String info = Vehicle.getVehicleInfo(v);
            displayArea.append(info + "\n");
        }
        displayArea.append("\n");
    }

    private void loadSampleData() {
        vehicleList.clear();
        
        Vehicle v1 = new Vehicle("Banana-boat", 2021);
        Vehicle c1 = new Car("toyota", 2020);
        Vehicle m1 = new Motorcycle("yamaha", 2020);
        Vehicle b1 = new Bicycle("trinx", 2020);

        vehicleList.add(v1);
        vehicleList.add(c1);
        vehicleList.add(m1);
        vehicleList.add(b1);

        displayArea.append("Sample data loaded successfully!\n");
        displayArea.append("Added 4 vehicles: Buggy, toyota, yamaha, trinx\n\n");
    }

    private String captureStartMessage(Vehicle v) {
        // Return appropriate message based on vehicle type
        if (v instanceof Car) {
            return "Car started.";
        } else if (v instanceof Motorcycle) {
            return "Motorcycle started.";
        } else if (v instanceof Bicycle) {
            return "Bicycle started.";
        } else {
            return "Vehicle started.";
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Program());
    }
}