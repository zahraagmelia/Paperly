package repository;

import model.Product;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductRepository {

    public void addProduct(Product product) throws SQLException {
        String sql = "INSERT INTO products (nama_produk, harga, stok, kategori) VALUES (?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, product.getNamaProduk());
            statement.setDouble(2, product.getHarga());
            statement.setInt(3, product.getStok());
            statement.setString(4, product.getKategori());

            statement.executeUpdate();
        }
    }

    public List<Product> getAllProducts() throws SQLException {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM products";

        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(sql)) {

            while (result.next()) {
                products.add(new Product(
                    result.getInt("id_produk"),
                    result.getString("nama_produk"),
                    result.getDouble("harga"),
                    result.getInt("stok"),
                    result.getString("kategori")
                ));
            }
        }

        return products;
    }

    public void updateProduct(Product product) throws SQLException {
        String sql = "UPDATE products SET nama_produk = ?, harga = ?, stok = ?, kategori = ? WHERE id_produk = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, product.getNamaProduk());
            statement.setDouble(2, product.getHarga());
            statement.setInt(3, product.getStok());
            statement.setString(4, product.getKategori());
            statement.setInt(5, product.getIdProduk());

            statement.executeUpdate();
        }
    }

    public void deleteProduct(int idProduk) throws SQLException {
        String sql = "DELETE FROM products WHERE id_produk = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, idProduk);
            statement.executeUpdate();
        }
    }
}
