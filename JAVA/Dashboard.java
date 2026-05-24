import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class Dashboard {

    JFrame frame;

    Dashboard(String username) {

        frame = new JFrame("FitSecure AI Dashboard");
        frame.setSize(600, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        // Main Panel
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(44, 62, 80));

        // Title
        JLabel title = new JLabel("Welcome " + username);
        title.setBounds(170, 20, 300, 30);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(Color.WHITE);

        panel.add(title);

        // Exercise Names
        String exercises[] = {
                "Squat",
                "Pushup",
                "High Knees",
                "Jumping Jack",
                "Mountain Climber"
        };

        // Python Files
        String files[] = {
                "squat.py",
                "pushup.py",
                "highknees.py",
                "jumpingjack.py",
                "mountain.py"
        };

        int y = 80;

        for(int i = 0; i < exercises.length; i++) {

            String fileName = files[i];

            JButton btn = new JButton(exercises[i]);

            btn.setBounds(180, y, 220, 40);

            btn.setBackground(new Color(52, 152, 219));
            btn.setForeground(Color.WHITE);

            btn.setFocusPainted(false);

            btn.setFont(new Font("Arial", Font.BOLD, 14));

            // Button Action
            btn.addActionListener(e -> {

                try {

                    ProcessBuilder pb = new ProcessBuilder(
                            "py",
                            "../PYTHON/" + fileName
                    );

                    pb.start();

                } catch(IOException err) {

                    JOptionPane.showMessageDialog(
                            frame,
                            "Python File Not Working"
                    );
                }

            });

            panel.add(btn);

            y += 60;
        }

        frame.add(panel);

        frame.setVisible(true);
    }
}