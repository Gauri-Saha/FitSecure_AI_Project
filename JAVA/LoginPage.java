import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginPage {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginPage().createUI());
    }

    public void createUI() {

        JFrame frame = new JFrame("FitSecure AI Login");
        frame.setSize(400, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        // Background
        JPanel background = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;

                GradientPaint gp = new GradientPaint(
                        0, 0, new Color(36, 37, 42),
                        0, getHeight(), new Color(52, 152, 219)
                );

                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        background.setLayout(null);

        // Card Panel
        JPanel card = new JPanel();
        card.setBounds(50, 100, 300, 300);
        card.setBackground(new Color(255, 255, 255, 230));
        card.setLayout(null);

        // Title
        JLabel title = new JLabel("LOGIN");
        title.setBounds(110, 20, 120, 30);
        title.setFont(new Font("Arial", Font.BOLD, 24));

        // Username
        JLabel userLabel = new JLabel("Username");
        userLabel.setBounds(30, 70, 100, 20);

        JTextField userField = new JTextField();
        userField.setBounds(30, 90, 230, 30);

        // Password
        JLabel passLabel = new JLabel("Password");
        passLabel.setBounds(30, 130, 100, 20);

        JPasswordField passField = new JPasswordField();
        passField.setBounds(30, 150, 230, 30);

        // Login Button
        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(30, 210, 230, 35);

        loginBtn.setBackground(new Color(46, 204, 113));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);
        loginBtn.setFont(new Font("Arial", Font.BOLD, 14));

        // Hover Effect
        loginBtn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                loginBtn.setBackground(new Color(39, 174, 96));
            }

            public void mouseExited(MouseEvent e) {
                loginBtn.setBackground(new Color(46, 204, 113));
            }
        });

        // Login Action
        loginBtn.addActionListener(e -> {

            String user = userField.getText();

            if(user.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please Enter Username");
                return;
            }

            frame.dispose();

            new Dashboard(user);

        });

        // Add Components
        card.add(title);
        card.add(userLabel);
        card.add(userField);
        card.add(passLabel);
        card.add(passField);
        card.add(loginBtn);

        background.add(card);

        frame.add(background);
        frame.setVisible(true);
    }
}