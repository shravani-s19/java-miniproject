import javax.swing.*;
import java.awt.*;

public class PreparednessScoreUI extends JFrame {
    JCheckBox[] qs = new JCheckBox[6];

    public PreparednessScoreUI() {
        setTitle("Preparedness Score Test");
        setSize(650, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        GradientPanel bg = new GradientPanel();
        bg.setLayout(null);

        JLabel title = new JLabel("Disaster Preparedness Quiz");
        title.setBounds(140, 20, 450, 40);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Color.white);
        bg.add(title);

        String[] questions = {
            "I store emergency food & water.",
            "I keep a first-aid kit ready.",
            "I know nearest shelters.",
            "I have emergency contacts saved.",
            "My family has a disaster communication plan.",
            "I stay updated through weather alerts."
        };

        int y = 100;
        for (int i = 0; i < questions.length; i++) {
            qs[i] = new JCheckBox(questions[i]);
            qs[i].setBounds(90, y, 500, 35);
            qs[i].setOpaque(false);
            qs[i].setForeground(Color.white);
            qs[i].setFont(new Font("Segoe UI", Font.PLAIN, 18));
            bg.add(qs[i]);
            y += 45;
        }

        RoundedButton calcBtn = new RoundedButton("Calculate Preparedness Score");
        calcBtn.setBounds(140, 380, 350, 50);
        calcBtn.addActionListener(e -> calculateScore());
        bg.add(calcBtn);

        add(bg);
        setVisible(true);
    }

    void calculateScore() {
        int count = 0;
        for (JCheckBox q : qs) if (q.isSelected()) count++;
        int score = (count * 100) / qs.length;
        JOptionPane.showMessageDialog(this, "Your Preparedness Score: " + score + "%");
    }
}
