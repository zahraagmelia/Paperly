package view.admin;

import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends JFrame {

    public AdminDashboard() {
        setTitle("Paperly - Admin Dashboard");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel title = new JLabel("PAPERLY - ADMIN DASHBOARD");
        title.setHorizontalAlignment(JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));

        JButton productButton = new JButton("Kelola Produk");
        JButton transactionButton = new JButton("Kelola Transaksi");
        JButton logoutButton = new JButton("Logout");

        JPanel menuPanel = new JPanel(new GridLayout(3, 1, 15, 15));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(60, 150, 60, 150));

        menuPanel.add(productButton);
        menuPanel.add(transactionButton);
        menuPanel.add(logoutButton);

        add(title, BorderLayout.NORTH);
        add(menuPanel, BorderLayout.CENTER);

        productButton.addActionListener(e -> {
            new ProductManagement().setVisible(true);
        });

        transactionButton.addActionListener(e -> {
            new TransactionManagement().setVisible(true);
        });

        logoutButton.addActionListener(e -> {
            new AdminLogin().setVisible(true);
            dispose();
        });

        setVisible(true);
    }
}
