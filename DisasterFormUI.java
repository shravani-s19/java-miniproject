import javax.swing.*;
import java.awt.*;

public class DisasterFormUI extends JFrame {
    JComboBox<String> disasterBox;
    RoundedTextField locationField;

    public DisasterFormUI() {
        setTitle("Disaster Planner Input");
        setSize(600, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        GradientPanel bg = new GradientPanel();
        bg.setLayout(null);

        JLabel lbl = new JLabel("Enter Disaster Details");
        lbl.setBounds(130, 30, 400, 40);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lbl.setForeground(Color.white);
        bg.add(lbl);

        JLabel l1 = new JLabel("Select Disaster Type:");
        l1.setBounds(120, 120, 200, 30);
        l1.setForeground(Color.white);
        l1.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        bg.add(l1);

        String[] types = {"Flood", "Cyclone", "Earthquake", "Heatwave", "Landslide"};
        disasterBox = new JComboBox<>(types);
        disasterBox.setBounds(320, 120, 160, 35);
        disasterBox.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        bg.add(disasterBox);

        JLabel l2 = new JLabel("Enter Location:");
        l2.setBounds(120, 175, 200, 30);
        l2.setForeground(Color.white);
        l2.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        bg.add(l2);

        locationField = new RoundedTextField(15);
        locationField.setBounds(320, 175, 160, 35);
        bg.add(locationField);

        RoundedButton proceed = new RoundedButton("Generate Checklist");
        proceed.setBounds(180, 260, 250, 50);
        proceed.addActionListener(e -> {
            String disaster = (String) disasterBox.getSelectedItem();
            String location = locationField.getText();
            if (location.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter location!");
                return;
            }
            new ChecklistUI(disaster, location);
        });
        bg.add(proceed);

        add(bg);
        setVisible(true);
    }
}
