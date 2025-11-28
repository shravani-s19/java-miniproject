import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class SheltersUI extends JFrame {
    JTable table;

    public SheltersUI() {
        setTitle("Safe Shelters");
        setSize(650, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        GradientPanel bg = new GradientPanel();
        bg.setLayout(null);

        JLabel title = new JLabel("Nearby Safe Shelters");
        title.setBounds(150, 20, 400, 40);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Color.white);
        bg.add(title);

        String[] cols = {"Location", "Shelter", "Contact"};
        String[][] data = new String[100][3];
        int row = 0;

        try (Connection con = DBConnection.getConnection()) {
            ResultSet rs = con.createStatement().executeQuery("SELECT location, shelter_name, contact FROM shelters");
            while (rs.next()) {
                data[row][0] = rs.getString(1);
                data[row][1] = rs.getString(2);
                data[row][2] = rs.getString(3);
                row++;
            }
        } catch (Exception e) {}

        table = new JTable(data, cols);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(50, 90, 540, 260);
        bg.add(sp);

        add(bg);
        setVisible(true);
    }
}
