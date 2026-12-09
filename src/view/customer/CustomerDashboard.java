
package view.customer;

import model.Customer;
import model.Product;
import model.Transaction;
import java.sql.SQLException;
import model.CartItem;
import repository.ProductRepository;
import repository.TransactionRepository;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CustomerDashboard extends JFrame {

    private Customer customer;
    private ProductRepository productRepository;
    private TransactionRepository transactionRepository;
    private JTable productTable;
    private DefaultTableModel tableModel;
    private List<CartItem> cart;

    public CustomerDashboard(Customer customer) {
        this.customer = customer;
        productRepository = new ProductRepository();
        transactionRepository = new TransactionRepository();
        cart = new ArrayList<>();

        setTitle("Paperly - Toko Alat Tulis");
        setSize(750, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel welcomeLabel = new JLabel(
            "Selamat datang, " + customer.getNamaCustomer(),
            SwingConstants.CENTER
        );
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 18));
        add(welcomeLabel, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(
            new String[]{"ID", "Nama Produk", "Harga", "Stok", "Kategori"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        productTable = new JTable(tableModel);
        add(new JScrollPane(productTable), BorderLayout.CENTER);

        JButton refreshButton = new JButton("Muat Ulang Produk");
        JButton addButton = new JButton("Tambah ke Keranjang");
        JButton cartButton = new JButton("Lihat Keranjang");
JButton historyButton = new JButton("Riwayat Pembelian");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(refreshButton);
        buttonPanel.add(addButton);
        buttonPanel.add(cartButton);
buttonPanel.add(historyButton);
historyButton.addActionListener(e -> showHistory());

        add(buttonPanel, BorderLayout.SOUTH);

        refreshButton.addActionListener(e -> loadProducts());
        addButton.addActionListener(e -> addToCart());
        cartButton.addActionListener(e -> showCart());

        loadProducts();
    }

    private void loadProducts() {
    tableModel.setRowCount(0);

    try {
        for (Product product : productRepository.getAllProducts()) {
            tableModel.addRow(new Object[]{
                product.getIdProduk(),
                product.getNamaProduk(),
                product.getHarga(),
                product.getStok(),
                product.getKategori()
            });
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this,
            "Gagal memuat produk: " + e.getMessage());
    }
}

    private void addToCart() {
        int selectedRow = productTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Pilih produk terlebih dahulu!");
            return;
        }

        int idProduk = (int) tableModel.getValueAt(selectedRow, 0);
        Product selectedProduct = null;

        try {
    for (Product product : productRepository.getAllProducts()) {
        if (product.getIdProduk() == idProduk) {
            selectedProduct = product;
            break;
        }
    }
} catch (SQLException e) {
    JOptionPane.showMessageDialog(this,
        "Gagal mengambil produk: " + e.getMessage());
    return;
}

        if (selectedProduct == null || selectedProduct.getStok() <= 0) {
            JOptionPane.showMessageDialog(this, "Stok produk habis!");
            return;
        }

        String input = JOptionPane.showInputDialog(this, "Masukkan jumlah:");

        if (input == null) return;

        try {
            int jumlah = Integer.parseInt(input);

            if (jumlah <= 0) {
                JOptionPane.showMessageDialog(this, "Jumlah harus lebih dari 0!");
                return;
            }

            CartItem existingItem = null;

            for (CartItem item : cart) {
                if (item.getProduct().getIdProduk() == idProduk) {
                    existingItem = item;
                    break;
                }
            }

            int jumlahSebelumnya = existingItem == null
                ? 0 : existingItem.getJumlah();

            if (jumlah + jumlahSebelumnya > selectedProduct.getStok()) {
                JOptionPane.showMessageDialog(this, "Jumlah melebihi stok!");
                return;
            }

            if (existingItem != null) {
                existingItem.setJumlah(jumlah + jumlahSebelumnya);
            } else {
                cart.add(new CartItem(selectedProduct, jumlah));
            }

            JOptionPane.showMessageDialog(this,
                "Produk berhasil ditambahkan ke keranjang!");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Masukkan jumlah berupa angka!");
        }
    }

    private void showCart() {
        if (cart.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Keranjang masih kosong!");
            return;
        }

        StringBuilder message = new StringBuilder("ISI KERANJANG\n\n");
        double total = 0;

        for (CartItem item : cart) {
            message.append(item.getProduct().getNamaProduk())
                   .append(" x ")
                   .append(item.getJumlah())
                   .append(" = Rp ")
                   .append(item.getSubtotal())
                   .append("\n");

            total += item.getSubtotal();
        }

        message.append("\nTotal: Rp ").append(total);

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

        int konfirmasi = JOptionPane.showConfirmDialog(
            this,
            "Lanjutkan checkout?",
            "Konfirmasi Pesanan",
            JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi != JOptionPane.YES_OPTION) return;

        try {
            transactionRepository.checkout(
                customer.getIdCustomer(),
                cart,
                pembayaran
            );

            cart.clear();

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
            transactionRepository.getCustomerHistory(customer.getIdCustomer());

        if (history.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Belum ada riwayat pembelian yang diterima.");
            return;
        }

        StringBuilder message = new StringBuilder("RIWAYAT PEMBELIAN\n\n");

        for (Transaction transaction : history) {
            message.append("ID Transaksi: ")
                   .append(transaction.getIdTransaksi())
                   .append("\nTanggal: ")
                   .append(transaction.getTanggal())
                   .append("\nTotal: Rp ")
                   .append(transaction.getTotalHarga())
                   .append("\nPembayaran: ")
                   .append(transaction.getMetodePembayaran())
                   .append("\nStatus: ")
                   .append(transaction.getStatus())
                   .append("\n-------------------------\n");
        }

        JOptionPane.showMessageDialog(this, message.toString());

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this,
            "Gagal mengambil riwayat: " + e.getMessage());
    }
}

}
