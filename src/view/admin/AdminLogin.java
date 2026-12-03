
package view.admin;

import model.Admin;
import repository.AdminRepository;

import javax.swing.*;
import java.awt.*;

public class AdminLogin extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private AdminRepository adminRepository;

    public AdminLogin() {
        adminRepository = new AdminRepository();

        setTitle("Paperly - Admin Login");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        JLabel title = new JLabel("PAPERLY ADMIN LOGIN");
        title.setHorizontalAlignment(JLabel.CENTER);

        usernameField = new JTextField();
        passwordField = new JPasswordField();

        JButton loginButton = new JButton("Login");

        panel.add(title);
        panel.add(usernameField);
        panel.add(passwordField);
        panel.add(loginButton);

        add(panel);

        loginButton.addActionListener(e -> login());
    }

    private void login() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        Admin admin = adminRepository.login(username, password);

        if (admin != null) {
            JOptionPane.showMessageDialog(this, "Selamat datang, " + admin.getNamaAdmin());

            new AdminDashboard();
            dispose();

        } else {
            JOptionPane.showMessageDialog(this, "Username atau password salah!");
        }
    }
}
