import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SecureLogin {

    static int attempts = 0;

    public static void main(String[] args) {

        JFrame frame = new JFrame("SecurePose AI - Login");
        frame.setSize(420, 320);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        // Title
        JLabel title = new JLabel("SecurePose AI");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBounds(120, 20, 250, 30);
        frame.add(title);

        // Username Label
        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(60, 80, 100, 25);
        frame.add(userLabel);

        JTextField userText = new JTextField();
        userText.setBounds(160, 80, 160, 30);
        frame.add(userText);

        // Password Label
        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(60, 130, 100, 25);
        frame.add(passLabel);

        JPasswordField passText = new JPasswordField();
        passText.setBounds(160, 130, 160, 30);
        frame.add(passText);

        // Login Button
        JButton loginButton = new JButton("Login");
        loginButton.setBounds(150, 190, 100, 35);
        frame.add(loginButton);

        // Action Listener
        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String username = userText.getText();
                String password = new String(passText.getPassword());

                if(username.equals("admin") && password.equals("1234")) {
                    JOptionPane.showMessageDialog(frame, "Login Successful!");
                    attempts = 0;
                } 
                else {
                    attempts++;
                    if(attempts >= 3) {
                        JOptionPane.showMessageDialog(frame, 
                            "Account Locked! Too many failed attempts.");
                        loginButton.setEnabled(false);
                    } else {
                        JOptionPane.showMessageDialog(frame, 
                            "Invalid Credentials! Attempts Left: " + (3 - attempts));
                    }
                }
            }
        });

        frame.setVisible(true);
    }
}