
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
setSize(950, 650);
setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
setLocationRelativeTo(null);
getContentPane().setBackground(new Color(248, 245, 236));

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        formPanel.setBackground(Color.WHITE);
formPanel.setBorder(BorderFactory.createCompoundBorder(
    BorderFactory.createLineBorder(new Color(225, 229, 217)),
    BorderFactory.createEmptyBorder(20, 25, 20, 25)
));

        nameField = new JTextField();
        priceField = new JTextField();
        stockField = new JTextField();
        categoryField = new JTextField();

        JLabel nameLabel = new JLabel("Nama Produk:");
nameLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
nameLabel.setForeground(new Color(52, 78, 65));
formPanel.add(nameLabel);
formPanel.add(nameField);

        JLabel priceLabel = new JLabel("Harga:");
priceLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
priceLabel.setForeground(new Color(52, 78, 65));
formPanel.add(priceLabel);
formPanel.add(priceField);

        JLabel stockLabel = new JLabel("Stok:");
stockLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
stockLabel.setForeground(new Color(52, 78, 65));
formPanel.add(stockLabel);
formPanel.add(stockField);

        JLabel categoryLabel = new JLabel("Kategori:");
categoryLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
categoryLabel.setForeground(new Color(52, 78, 65));
formPanel.add(categoryLabel);
formPanel.add(categoryField);

        JButton addButton = new JButton("Tambah");
        JButton editButton = new JButton("Edit");
        JButton deleteButton = new JButton("Hapus");

addButton.setBackground(new Color(143, 175, 145));
addButton.setForeground(new Color(52, 78, 65));
addButton.setFocusPainted(false);

editButton.setBackground(new Color(52, 78, 65));
editButton.setForeground(Color.WHITE);
editButton.setFocusPainted(false);

deleteButton.setBackground(new Color(184, 105, 95));
deleteButton.setForeground(Color.WHITE);
deleteButton.setFocusPainted(false);


        formPanel.add(addButton);
        formPanel.add(editButton);

        String[] columns = {
            "ID", "Nama Produk", "Harga", "Stok", "Kategori"
        };

        tableModel = new DefaultTableModel(columns, 0);
        productTable = new JTable(tableModel);

productTable.setRowHeight(30);
productTable.setFont(new Font("SansSerif", Font.PLAIN, 13));
productTable.setForeground(new Color(52, 78, 65));
productTable.setGridColor(new Color(230, 232, 222));
productTable.setSelectionBackground(new Color(210, 226, 207));
productTable.setSelectionForeground(new Color(52, 78, 65));

productTable.getTableHeader().setBackground(new Color(143, 175, 145));
productTable.getTableHeader().setForeground(Color.WHITE);
productTable.getTableHeader().setFont(
    new Font("SansSerif", Font.BOLD, 13)
);
productTable.getTableHeader().setPreferredSize(new Dimension(0, 38));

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

