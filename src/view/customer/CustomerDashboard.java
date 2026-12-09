
package view.customer;

import model.Customer;
import model.Product;
import model.Transaction;
import model.CartItem;
import repository.ProductRepository;
import repository.TransactionRepository;
import payment.PaymentMethod;
import payment.TransferBankPayment;
import payment.EWalletPayment;
import payment.CODPayment;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class CustomerDashboard extends JFrame {

    private final Customer customer;
    private final ProductRepository productRepository;
    private final TransactionRepository transactionRepository;
    private final List<CartItem> cart;

    private JPanel productPanel;
    private JLabel cartLabel;

    private final Color SAGE = new Color(143, 175, 145);
    private final Color DARK_GREEN = new Color(52, 78, 65);
    private final Color CREAM = new Color(248, 245, 236);
    private final Color WHITE = Color.WHITE;

    public CustomerDashboard(Customer customer) {
        this.customer = customer;
        productRepository = new ProductRepository();
        transactionRepository = new TransactionRepository();
        cart = new ArrayList<>();

        setTitle("Paperly - Your Everyday Stationery Store");
        setSize(1100, 720);
        setMinimumSize(new Dimension(850, 600));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(CREAM);
        setLayout(new BorderLayout());

        add(createHeader(), BorderLayout.NORTH);
        add(createMainContent(), BorderLayout.CENTER);
        add(createFooter(), BorderLayout.SOUTH);

        loadProducts();
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(DARK_GREEN);
        header.setBorder(new EmptyBorder(22, 35, 22, 35));

        JPanel brandPanel = new JPanel();
        brandPanel.setOpaque(false);
        brandPanel.setLayout(new BoxLayout(brandPanel, BoxLayout.Y_AXIS));

        JLabel brand = new JLabel("Paperly.");
        brand.setFont(new Font("SansSerif", Font.BOLD, 30));
        brand.setForeground(WHITE);

        JLabel tagline = new JLabel("Your Everyday Stationery Store");
        tagline.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tagline.setForeground(new Color(225, 235, 222));

        brandPanel.add(brand);
        brandPanel.add(Box.createVerticalStrut(3));
        brandPanel.add(tagline);

        JLabel welcome = new JLabel(
            "Halo, " + customer.getNamaCustomer() + "  ♡"
        );
        welcome.setFont(new Font("SansSerif", Font.BOLD, 16));
        welcome.setForeground(WHITE);

        header.add(brandPanel, BorderLayout.WEST);
        header.add(welcome, BorderLayout.EAST);

        return header;
    }

    private JPanel createMainContent() {
        JPanel main = new JPanel(new BorderLayout(15, 18));
        main.setBackground(CREAM);
        main.setBorder(new EmptyBorder(25, 35, 20, 35));

        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setOpaque(false);

        JPanel textPanel = new JPanel();
        textPanel.setOpaque(false);
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Temukan Alat Tulis Favoritmu");
        title.setFont(new Font("SansSerif", Font.BOLD, 23));
        title.setForeground(DARK_GREEN);

        JLabel subtitle = new JLabel(
            "Lengkapi kebutuhan belajar dan kreativitasmu bersama Paperly."
        );
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(new Color(110, 110, 100));

        textPanel.add(title);
        textPanel.add(Box.createVerticalStrut(7));
        textPanel.add(subtitle);

        JButton refreshButton = createButton("↻  Muat Ulang", SAGE, DARK_GREEN);
        refreshButton.addActionListener(e -> loadProducts());

        titlePanel.add(textPanel, BorderLayout.WEST);
        titlePanel.add(refreshButton, BorderLayout.EAST);

        productPanel = new JPanel(new GridLayout(0, 3, 18, 18));
        productPanel.setBackground(CREAM);
        productPanel.setBorder(new EmptyBorder(5, 3, 15, 3));

        JScrollPane scrollPane = new JScrollPane(productPanel);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(CREAM);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        main.add(titlePanel, BorderLayout.NORTH);
        main.add(scrollPane, BorderLayout.CENTER);

        return main;
    }

    private JPanel createFooter() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 15));
        footer.setBackground(WHITE);
        footer.setBorder(new EmptyBorder(5, 10, 5, 10));

        JButton cartButton = createButton(
            "🛒  Lihat Keranjang", DARK_GREEN, WHITE
        );

        JButton historyButton = createButton(
            "Riwayat Pembelian", SAGE, DARK_GREEN
        );

        cartLabel = new JLabel("Keranjang: 0 produk");
        cartLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        cartLabel.setForeground(DARK_GREEN);

        cartButton.addActionListener(e -> showCart());
        historyButton.addActionListener(e -> showHistory());

        footer.add(cartLabel);
        footer.add(cartButton);
        footer.add(historyButton);

        return footer;
    }

    private JButton createButton(String text, Color background, Color foreground) {
        JButton button = new JButton(text);
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setForeground(foreground);
        button.setBackground(background);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(11, 18, 11, 18));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    private void loadProducts() {
        productPanel.removeAll();

        try {
            List<Product> products = productRepository.getAllProducts();

            if (products.isEmpty()) {
                JLabel empty = new JLabel(
                    "Belum ada produk tersedia.",
                    SwingConstants.CENTER
                );
                empty.setFont(new Font("SansSerif", Font.PLAIN, 16));
                productPanel.add(empty);
            } else {
                for (Product product : products) {
                    productPanel.add(createProductCard(product));
                }
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                this,
                "Gagal memuat produk: " + e.getMessage()
            );
        }

        productPanel.revalidate();
        productPanel.repaint();
    }

    private JPanel createProductCard(Product product) {
        JPanel card = new JPanel(new BorderLayout(8, 12));
        card.setBackground(WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(225, 229, 217)),
            new EmptyBorder(18, 15, 18, 15)
        ));

        JLabel illustration = new JLabel(
            getProductEmoji(product),
            SwingConstants.CENTER
        );
        illustration.setFont(new Font("SansSerif", Font.PLAIN, 48));
        illustration.setOpaque(true);
        illustration.setBackground(new Color(239, 243, 232));
        illustration.setPreferredSize(new Dimension(150, 115));

        JPanel details = new JPanel();
        details.setOpaque(false);
        details.setLayout(new BoxLayout(details, BoxLayout.Y_AXIS));

        JLabel name = new JLabel(product.getNamaProduk());
        name.setFont(new Font("SansSerif", Font.BOLD, 16));
        name.setForeground(DARK_GREEN);
        name.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel category = new JLabel(product.getKategori());
        category.setFont(new Font("SansSerif", Font.PLAIN, 12));
        category.setForeground(new Color(125, 135, 115));
        category.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel price = new JLabel(formatRupiah(product.getHarga()));
        price.setFont(new Font("SansSerif", Font.BOLD, 17));
        price.setForeground(new Color(91, 135, 91));
        price.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel stock = new JLabel("Stok tersedia: " + product.getStok());
        stock.setFont(new Font("SansSerif", Font.PLAIN, 12));
        stock.setForeground(Color.GRAY);
        stock.setAlignmentX(Component.LEFT_ALIGNMENT);

        details.add(name);
        details.add(Box.createVerticalStrut(5));
        details.add(category);
        details.add(Box.createVerticalStrut(10));
        details.add(price);
        details.add(Box.createVerticalStrut(5));
        details.add(stock);

        JButton addButton = createButton(
            "+  Tambah ke Keranjang", DARK_GREEN, WHITE
        );
        addButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        addButton.setEnabled(product.getStok() > 0);
        addButton.addActionListener(e -> addToCart(product));

        card.add(illustration, BorderLayout.NORTH);
        card.add(details, BorderLayout.CENTER);
        card.add(addButton, BorderLayout.SOUTH);

        return card;
    }

    private String getProductEmoji(Product product) {
        String name = product.getNamaProduk().toLowerCase();
        String category = product.getKategori().toLowerCase();

        if (name.contains("buku") || category.contains("buku")) {
            return "📚";
        } else if (name.contains("pulpen") || name.contains("pena")) {
            return "🖊️";
        } else if (name.contains("pensil")) {
            return "✏️";
        } else if (name.contains("penghapus")) {
            return "🧽";
        } else if (name.contains("tas")) {
            return "🎒";
        } else if (name.contains("penggaris")) {
            return "📏";
        } else {
            return "✂️";
        }
    }

    private String formatRupiah(double amount) {
        NumberFormat formatter = NumberFormat.getCurrencyInstance(
            new Locale("id", "ID")
        );
        return formatter.format(amount);
    }

    private void addToCart(Product selectedProduct) {
        if (selectedProduct.getStok() <= 0) {
            JOptionPane.showMessageDialog(this, "Stok produk habis!");
            return;
        }

        String input = JOptionPane.showInputDialog(
            this,
            "Masukkan jumlah " + selectedProduct.getNamaProduk() + ":"
        );

        if (input == null) return;

        try {
            int jumlah = Integer.parseInt(input);

            if (jumlah <= 0) {
                JOptionPane.showMessageDialog(
                    this, "Jumlah harus lebih dari 0!"
                );
                return;
            }

            CartItem existingItem = null;

            for (CartItem item : cart) {
                if (item.getProduct().getIdProduk()
                    == selectedProduct.getIdProduk()) {
                    existingItem = item;
                    break;
                }
            }

            int jumlahSebelumnya = existingItem == null
                ? 0 : existingItem.getJumlah();

            if (jumlah + jumlahSebelumnya > selectedProduct.getStok()) {
                JOptionPane.showMessageDialog(
                    this, "Jumlah melebihi stok!"
                );
                return;
            }

            if (existingItem != null) {
                existingItem.setJumlah(jumlah + jumlahSebelumnya);
            } else {
                cart.add(new CartItem(selectedProduct, jumlah));
            }

            updateCartLabel();

            JOptionPane.showMessageDialog(
                this,
                "Produk berhasil ditambahkan ke keranjang! ♡"
            );

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                this, "Masukkan jumlah berupa angka!"
            );
        }
    }

    private void updateCartLabel() {
        int totalItem = 0;

        for (CartItem item : cart) {
            totalItem += item.getJumlah();
        }

        cartLabel.setText("Keranjang: " + totalItem + " produk");
    }

    private void showCart() {
        if (cart.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Keranjang masih kosong!"
            );
            return;
        }

        StringBuilder message = new StringBuilder("ISI KERANJANG\n\n");
        double total = 0;

        for (CartItem item : cart) {
            message.append(item.getProduct().getNamaProduk())
                .append(" x ")
                .append(item.getJumlah())
                .append(" = ")
                .append(formatRupiah(item.getSubtotal()))
                .append("\n");

            total += item.getSubtotal();
        }

        message.append("\nTotal: ").append(formatRupiah(total));

        Object[] options = {"Checkout", "Kembali"};

        int pilihan = JOptionPane.showOptionDialog(
            this,
            message.toString(),
            "Keranjang Belanja",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.INFORMATION_MESSAGE,
            null,
            options,
            options[0]
        );

        if (pilihan == 0) {
            checkout();
        }
    }

    private void checkout() {
     if (cart.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Keranjang masih kosong!");
        return;
    }

    String[] metode = {
        "Transfer Bank",
        "E-Wallet",
        "COD"
    };

    String pembayaran = (String) JOptionPane.showInputDialog(
        this,
        "Pilih metode pembayaran:",
        "Checkout",
        JOptionPane.QUESTION_MESSAGE,
        null,
        metode,
        metode[0]
    );

    if (pembayaran == null) return;

    PaymentMethod paymentMethod;

    switch (pembayaran) {
        case "Transfer Bank":
            paymentMethod = new TransferBankPayment();
            break;
        case "E-Wallet":
            paymentMethod = new EWalletPayment();
            break;
        case "COD":
            paymentMethod = new CODPayment();
            break;
        default:
            return;
    }

    double total = 0;
    for (CartItem item : cart) {
        total += item.getSubtotal();
    }

    int konfirmasi = JOptionPane.showConfirmDialog(
        this,
        paymentMethod.prosesPembayaran(total) + "\n\nLanjutkan checkout?",
        "Konfirmasi Pesanan",
        JOptionPane.YES_NO_OPTION
    );

    if (konfirmasi != JOptionPane.YES_OPTION) return;

    try {
        transactionRepository.checkout(
            customer.getIdCustomer(),
            cart,
            paymentMethod.getNamaMetode()
        );

        cart.clear();
        updateCartLabel();

        JOptionPane.showMessageDialog(
            this,
            "Pesanan berhasil dibuat!\nMenunggu persetujuan Admin."
        );

        loadProducts();

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(
            this,
            "Checkout gagal: " + e.getMessage()
        );
    }
}

    private void showHistory() {
        try {
            List<Transaction> history =
                transactionRepository.getCustomerHistory(
                    customer.getIdCustomer()
                );

            if (history.isEmpty()) {
                JOptionPane.showMessageDialog(
                    this,
                    "Belum ada riwayat pembelian yang diterima."
                );
                return;
            }

            StringBuilder message =
                new StringBuilder("RIWAYAT PEMBELIAN\n\n");

            for (Transaction transaction : history) {
                message.append("ID Transaksi: ")
                    .append(transaction.getIdTransaksi())
                    .append("\nTanggal: ")
                    .append(transaction.getTanggal())
                    .append("\nTotal: ")
                    .append(formatRupiah(transaction.getTotalHarga()))
                    .append("\nPembayaran: ")
                    .append(transaction.getMetodePembayaran())
                    .append("\nStatus: ")
                    .append(transaction.getStatus())
                    .append("\n-------------------------\n");
            }

            JOptionPane.showMessageDialog(this, message.toString());

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                this,
                "Gagal mengambil riwayat: " + e.getMessage()
            );
        }
    }
}
