import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.ArrayList;

public class ChecklistUI extends JFrame {
    JTextArea area;
    String disaster, location;

    public ChecklistUI(String disaster, String location) {
        this.disaster = disaster;
        this.location = location;

        setTitle("Checklist " + disaster);
        setSize(700, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        GradientPanel bg = new GradientPanel();
        bg.setLayout(null);

        JLabel title = new JLabel("Emergency Checklist " + disaster);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Color.white);
        title.setBounds(120, 20, 500, 50);
        bg.add(title);

        area = new JTextArea();
        area.setBorder(null);
        area.setFont(new Font("Segoe UI", Font.PLAIN, 18));

        JScrollPane scroll = new JScrollPane(area);
        scroll.setBounds(70, 100, 540, 300);
        bg.add(scroll);

        RoundedButton save = new RoundedButton("Save to Database");
        save.setBounds(210, 430, 270, 50);
        save.addActionListener(e -> saveChecklist());
        bg.add(save);

        loadChecklist(); // fetch pre-defined items
        add(bg);
        setVisible(true);
    }

    private void loadChecklist() {
        area.setText("");
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "SELECT item FROM checklist WHERE disaster_type=?");
            ps.setString(1, disaster);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                area.append("~ " + rs.getString(1) + "\n");
            }
        } catch (Exception e) {
            area.setText("Error loading checklist: " + e.getMessage());
        }
    }

    private void saveChecklist() {
        try (Connection con = DBConnection.getConnection()) {
            String[] lines = area.getText().split("\n");
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO checklist(disaster_type, item, essential) VALUES(?,?,true)");

            for (String line : lines) {
                if (!line.trim().isEmpty()) {
                    ps.setString(1, disaster);
                    ps.setString(2, line.replace("• ", ""));
                    ps.addBatch();
                }
            }
            ps.executeBatch();
            JOptionPane.showMessageDialog(this, "Checklist Saved Successfully!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
}
