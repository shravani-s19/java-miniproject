import javax.swing.*;
import java.awt.*;

public class DashboardUI extends JFrame {
    public DashboardUI() {
        setTitle("Disaster Preparedness Planner - SDG 13");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        GradientPanel bg = new GradientPanel();
        bg.setLayout(null);

        JLabel title = new JLabel("SDG 13 Climate Action");
        title.setBounds(250, 40, 500, 60);
        title.setFont(new Font("Segoe UI", Font.BOLD, 35));
        title.setForeground(Color.white);
        bg.add(title);

        RoundedButton b1 = new RoundedButton("Plan Disaster Checklist");
        b1.setBounds(300,160,300,55);
        b1.addActionListener(e -> new DisasterFormUI());
        bg.add(b1);

        RoundedButton b2 = new RoundedButton("Safe Shelters");
        b2.setBounds(300,240,300,55);
        b2.addActionListener(e -> new SheltersUI());
        bg.add(b2);

        RoundedButton b3 = new RoundedButton("Emergency Contacts");
        b3.setBounds(300,320,300,55);
        b3.addActionListener(e -> new ContactsUI());
        bg.add(b3);

        RoundedButton b4 = new RoundedButton("Preparedness Score Test");
        b4.setBounds(300,400,300,55);
        b4.addActionListener(e -> new PreparednessScoreUI());
        bg.add(b4);

        add(bg);
        setVisible(true);
    }
}
