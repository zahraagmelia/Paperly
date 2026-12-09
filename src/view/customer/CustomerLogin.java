package view.customer;

import model.Customer;
import repository.CustomerRepository;

import javax.swing.*;
import java.awt.*;

public class CustomerLogin extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private CustomerRepository customerRepository;

    public CustomerLogin() {
        customerRepository = new CustomerRepository();

        setTitle("Paperly - Login Customer");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(5, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel title = new JLabel("LOGIN CUSTOMER", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));

        usernameField = new JTextField();
        passwordField = new JPasswordField();

        JButton loginButton = new JButton("Login");
        JButton registerButton = new JButton("Daftar Akun");

        panel.add(title);
        panel.add(new JLabel("Username:"));
        panel.add(usernameField);
        panel.add(new JLabel("Password:"));
        panel.add(passwordField);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(loginButton);
        buttonPanel.add(registerButton);

        add(panel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        loginButton.addActionListener(e -> login());
        registerButton.addActionListener(e -> register());
    }

    private void login() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        Customer customer = customerRepository.login(username, password);

        if (customer != null) {
            JOptionPane.showMessageDialog(this, "Selamat datang, " + customer.getNamaCustomer());
            new CustomerDashboard(customer).setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Username atau password salah!");
        }
    }

    private void register() {
        String nama = JOptionPane.showInputDialog(this, "Nama lengkap:");
        if (nama == null || nama.trim().isEmpty()) return;

        String username = JOptionPane.showInputDialog(this, "Buat username:");
        if (username == null || username.trim().isEmpty()) return;

        String password = JOptionPane.showInputDialog(this, "Buat password:");
        if (password == null || password.trim().isEmpty()) return;

        boolean berhasil = customerRepository.register(username, password, nama);

        if (berhasil) {
            JOptionPane.showMessageDialog(this, "Pendaftaran berhasil! Silakan login.");
        } else {
            JOptionPane.showMessageDialog(this, "Pendaftaran gagal. Username mungkin sudah digunakan.");
        }
    }
}