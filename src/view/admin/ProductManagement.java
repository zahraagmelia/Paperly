
package view.admin;

import model.Product;
import repository.ProductRepository;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class ProductManagement extends JFrame {

    private JTextField nameField, priceField, stockField, categoryField;
    private JTable productTable;
    private DefaultTableModel tableModel;
    private ProductRepository repository;

    public ProductManagement() {
        repository = new ProductRepository();

        setTitle("Paperly - Kelola Produk");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        nameField = new JTextField();
        priceField = new JTextField();
        stockField = new JTextField();
        categoryField = new JTextField();

        formPanel.add(new JLabel("Nama Produk:"));
        formPanel.add(nameField);

        formPanel.add(new JLabel("Harga:"));
        formPanel.add(priceField);

        formPanel.add(new JLabel("Stok:"));
        formPanel.add(stockField);

        formPanel.add(new JLabel("Kategori:"));
        formPanel.add(categoryField);

        JButton addButton = new JButton("Tambah");
        JButton editButton = new JButton("Edit");
        JButton deleteButton = new JButton("Hapus");

        formPanel.add(addButton);
        formPanel.add(editButton);

        String[] columns = {
            "ID", "Nama Produk", "Harga", "Stok", "Kategori"
        };

        tableModel = new DefaultTableModel(columns, 0);
        productTable = new JTable(tableModel);

productTable.getSelectionModel().addListSelectionListener(e -> {
    if (!e.getValueIsAdjusting()) {
        int row = productTable.getSelectedRow();

        if (row != -1) {
            nameField.setText(tableModel.getValueAt(row, 1).toString());
            priceField.setText(tableModel.getValueAt(row, 2).toString());
            stockField.setText(tableModel.getValueAt(row, 3).toString());
            categoryField.setText(tableModel.getValueAt(row, 4).toString());
        }
    }
});


        JPanel bottomPanel = new JPanel();
        bottomPanel.add(deleteButton);

        add(formPanel, BorderLayout.NORTH);
        add(new JScrollPane(productTable), BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addProduct());
        editButton.addActionListener(e -> editProduct());
        deleteButton.addActionListener(e -> deleteProduct());

        loadProducts();
        setVisible(true);
    }

    private void loadProducts() {
        tableModel.setRowCount(0);

        try {
            List<Product> products = repository.getAllProducts();

            for (Product product : products) {
                tableModel.addRow(new Object[]{
                    product.getIdProduk(),
                    product.getNamaProduk(),
                    product.getHarga(),
                    product.getStok(),
                    product.getKategori()
                });
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void addProduct() {
        try {
            Product product = new Product(
                0,
                nameField.getText(),
                Double.parseDouble(priceField.getText()),
                Integer.parseInt(stockField.getText()),
                categoryField.getText()
            );

            repository.addProduct(product);
            loadProducts();
            clearFields();

            JOptionPane.showMessageDialog(this, "Produk berhasil ditambahkan!");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Harga dan stok harus berupa angka!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void editProduct() {
        int row = productTable.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih produk terlebih dahulu!");
            return;
        }

        try {
            Product product = new Product(
                (int) tableModel.getValueAt(row, 0),
                nameField.getText(),
                Double.parseDouble(priceField.getText()),
                Integer.parseInt(stockField.getText()),
                categoryField.getText()
            );

            repository.updateProduct(product);
            loadProducts();
            clearFields();

            JOptionPane.showMessageDialog(this, "Produk berhasil diperbarui!");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Harga dan stok harus berupa angka!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void deleteProduct() {
        int row = productTable.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih produk yang ingin dihapus!");
            return;
        }

        int id = (int) tableModel.getValueAt(row, 0);

        try {
            repository.deleteProduct(id);
            loadProducts();
            clearFields();

            JOptionPane.showMessageDialog(this, "Produk berhasil dihapus!");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void clearFields() {
        nameField.setText("");
        priceField.setText("");
        stockField.setText("");
        categoryField.setText("");
    }
}

