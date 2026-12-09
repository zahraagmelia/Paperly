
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
        setSize(450, 350);
	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	setLocationRelativeTo(null);

	getContentPane().setBackground(new Color(248, 245, 236));

        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));
	panel.setBackground(Color.WHITE);
	panel.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(225, 229, 217)),
        BorderFactory.createEmptyBorder(30, 35, 30, 35)
	));

        JLabel title = new JLabel("PAPERLY ADMIN LOGIN");
	title.setHorizontalAlignment(JLabel.CENTER);
	title.setFont(new Font("SansSerif", Font.BOLD, 20));
	title.setForeground(new Color(52, 78, 65));

        usernameField = new JTextField();
	usernameField.setBorder(BorderFactory.createTitledBorder("Username"));

	passwordField = new JPasswordField();
	passwordField.setBorder(BorderFactory.createTitledBorder("Password"));

        JButton loginButton = new JButton("Login");
	loginButton.setBackground(new Color(52, 78, 65));
	loginButton.setForeground(Color.WHITE);
	loginButton.setFont(new Font("SansSerif", Font.BOLD, 14));
	loginButton.setFocusPainted(false);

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
