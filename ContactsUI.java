import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class ContactsUI extends JFrame {
    JTable table;

    public ContactsUI() {
        setTitle("Emergency Contacts");
        setSize(650, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        GradientPanel bg = new GradientPanel();
        bg.setLayout(null);

        JLabel title = new JLabel("Important Emergency Contacts");
        title.setBounds(120, 20, 420, 40);
        title.setFont(new Font("Segoe UI", Font.BOLD, 25));
        title.setForeground(Color.white);
        bg.add(title);

        String[] cols = {"Name", "Role", "Phone"};
        String[][] data = new String[100][3];
        int row = 0;

        try (Connection con = DBConnection.getConnection()) {
            ResultSet rs = con.createStatement().executeQuery("SELECT name, role, phone FROM contacts");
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
