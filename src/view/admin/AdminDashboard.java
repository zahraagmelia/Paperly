
package view.admin;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class AdminDashboard extends JFrame {

    private final Color SAGE = new Color(143, 175, 145);
    private final Color DARK_GREEN = new Color(52, 78, 65);
    private final Color CREAM = new Color(248, 245, 236);
    private final Color WHITE = Color.WHITE;

    public AdminDashboard() {
        setTitle("Paperly - Admin Dashboard");
        setSize(1000, 650);
        setMinimumSize(new Dimension(800, 550));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        getContentPane().setBackground(CREAM);
        setLayout(new BorderLayout());

        add(createSidebar(), BorderLayout.WEST);
        add(createMainPanel(), BorderLayout.CENTER);

        setVisible(true);
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(230, 0));
        sidebar.setBackground(DARK_GREEN);
        sidebar.setBorder(new EmptyBorder(30, 20, 25, 20));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        JLabel logo = new JLabel("Paperly.");
        logo.setFont(new Font("SansSerif", Font.BOLD, 30));
        logo.setForeground(WHITE);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("ADMIN PANEL");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 12));
        subtitle.setForeground(new Color(210, 225, 210));
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(5));
        sidebar.add(subtitle);
        sidebar.add(Box.createVerticalStrut(55));

        JLabel menuTitle = new JLabel("MENU UTAMA");
        menuTitle.setFont(new Font("SansSerif", Font.BOLD, 11));
        menuTitle.setForeground(new Color(190, 210, 190));
        menuTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(menuTitle);
        sidebar.add(Box.createVerticalStrut(18));

        JButton productButton = createMenuButton("  Kelola Produk");
        JButton transactionButton = createMenuButton("  Kelola Transaksi");

        productButton.addActionListener(e ->
            new ProductManagement().setVisible(true)
        );

        transactionButton.addActionListener(e ->
            new TransactionManagement().setVisible(true)
        );

        sidebar.add(productButton);
        sidebar.add(Box.createVerticalStrut(12));
        sidebar.add(transactionButton);

        sidebar.add(Box.createVerticalGlue());

        JButton logoutButton = createMenuButton("  Logout");
        logoutButton.setBackground(new Color(76, 103, 85));

        logoutButton.addActionListener(e -> {
            new AdminLogin().setVisible(true);
            dispose();
        });

        sidebar.add(logoutButton);

        return sidebar;
    }

    private JButton createMenuButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("SansSerif", Font.BOLD, 14));
        button.setForeground(WHITE);
        button.setBackground(DARK_GREEN);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(14, 12, 14, 12));
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    private JPanel createMainPanel() {
        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(CREAM);
        main.setBorder(new EmptyBorder(45, 40, 35, 40));

        JPanel heading = new JPanel();
        heading.setOpaque(false);
        heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));

        JLabel welcome = new JLabel("Selamat Datang, Admin!");
        welcome.setFont(new Font("SansSerif", Font.BOLD, 27));
        welcome.setForeground(DARK_GREEN);

        JLabel description = new JLabel(
            "Kelola toko dan pesanan Paperly dengan mudah."
        );
        description.setFont(new Font("SansSerif", Font.PLAIN, 14));
        description.setForeground(new Color(110, 110, 100));

        heading.add(welcome);
        heading.add(Box.createVerticalStrut(10));
        heading.add(description);

        JPanel cards = new JPanel(new GridLayout(1, 2, 22, 22));
        cards.setOpaque(false);

        cards.add(createFeatureCard(
            "📦",
            "Kelola Produk",
            "Tambah, edit, dan hapus produk alat tulis.",
            "Buka Kelola Produk",
            () -> new ProductManagement().setVisible(true)
        ));

        cards.add(createFeatureCard(
            "🧾",
            "Kelola Transaksi",
            "Periksa pesanan dan kelola persetujuan transaksi.",
            "Buka Kelola Transaksi",
            () -> new TransactionManagement().setVisible(true)
        ));

        JPanel content = new JPanel(new BorderLayout(0, 45));
        content.setOpaque(false);
        content.add(heading, BorderLayout.NORTH);
        content.add(cards, BorderLayout.CENTER);

        JLabel footer = new JLabel(
            "Paperly  |  Your Everyday Stationery Store"
        );
        footer.setFont(new Font("SansSerif", Font.PLAIN, 12));
        footer.setForeground(new Color(130, 130, 120));

        main.add(content, BorderLayout.CENTER);
        main.add(footer, BorderLayout.SOUTH);

        return main;
    }

    private JPanel createFeatureCard(
        String emoji,
        String title,
        String description,
        String buttonText,
        Runnable action
    ) {
        JPanel card = new JPanel();
        card.setBackground(WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(225, 229, 217)),
            new EmptyBorder(25, 20, 25, 20)
        ));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel icon = new JLabel(emoji);
        icon.setFont(new Font("SansSerif", Font.PLAIN, 42));
        icon.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 19));
        titleLabel.setForeground(DARK_GREEN);
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel descriptionLabel = new JLabel(
            "<html><div style='width:190px'>"
                + description + "</div></html>"
        );
        descriptionLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        descriptionLabel.setForeground(new Color(110, 110, 100));
        descriptionLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton openButton = new JButton(buttonText);
        openButton.setFont(new Font("SansSerif", Font.BOLD, 12));
        openButton.setForeground(WHITE);
        openButton.setBackground(DARK_GREEN);
        openButton.setFocusPainted(false);
        openButton.setBorder(new EmptyBorder(12, 14, 12, 14));
        openButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        openButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        openButton.addActionListener(e -> action.run());

        card.add(icon);
        card.add(Box.createVerticalStrut(20));
        card.add(titleLabel);
        card.add(Box.createVerticalStrut(12));
        card.add(descriptionLabel);
        card.add(Box.createVerticalGlue());
        card.add(Box.createVerticalStrut(20));
        card.add(openButton);

        return card;
    }
}
