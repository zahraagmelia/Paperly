package repository;

import model.Transaction;
import model.CartItem;
import java.time.LocalDate;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionRepository {

    public List<Transaction> getAllTransactions() throws SQLException {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT * FROM transactions";

        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(sql)) {

            while (result.next()) {
                transactions.add(new Transaction(
                    result.getInt("id_transaksi"),
                    result.getInt("id_customer"),
                    java.time.LocalDate.parse(result.getString("tanggal")),
                    result.getDouble("total_harga"),
                    result.getString("metode_pembayaran"),
                    result.getString("status")
                ));
            }
        }

        return transactions;
    }

    public void acceptTransaction(int idTransaksi) throws SQLException {
        String sql = "UPDATE transactions SET status = ? WHERE id_transaksi = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, "Diterima");
            statement.setInt(2, idTransaksi);

            statement.executeUpdate();
        }
    }

public void checkout(int idCustomer, List<CartItem> cart, String metodePembayaran)
        throws SQLException {

    Connection connection = DatabaseConnection.getConnection();

    try {
        connection.setAutoCommit(false);

        String sql = """
                INSERT INTO transactions
                (id_customer, tanggal, total_harga, metode_pembayaran, status)
                VALUES (?, ?, ?, ?, ?)
                """;

        double total = 0;
        for (CartItem item : cart) {
            total += item.getSubtotal();
        }

        int idTransaksi;

        try (PreparedStatement statement = connection.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setInt(1, idCustomer);
            statement.setString(2, LocalDate.now().toString());
            statement.setDouble(3, total);
            statement.setString(4, metodePembayaran);
            statement.setString(5, "Menunggu");

            statement.executeUpdate();

            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (!keys.next()) {
                    throw new SQLException("ID transaksi gagal dibuat.");
                }
                idTransaksi = keys.getInt(1);
            }
        }

        String detailSql = """
                INSERT INTO transaction_details
                (id_transaksi, id_produk, jumlah, harga)
                VALUES (?, ?, ?, ?)
                """;

        String stockSql = """
                UPDATE products SET stok = stok - ?
                WHERE id_produk = ? AND stok >= ?
                """;

        try (PreparedStatement detailStatement = connection.prepareStatement(detailSql);
             PreparedStatement stockStatement = connection.prepareStatement(stockSql)) {

            for (CartItem item : cart) {
                detailStatement.setInt(1, idTransaksi);
                detailStatement.setInt(2, item.getProduct().getIdProduk());
                detailStatement.setInt(3, item.getJumlah());
                detailStatement.setDouble(4, item.getProduct().getHarga());
                detailStatement.executeUpdate();

                stockStatement.setInt(1, item.getJumlah());
                stockStatement.setInt(2, item.getProduct().getIdProduk());
                stockStatement.setInt(3, item.getJumlah());

                if (stockStatement.executeUpdate() == 0) {
                    throw new SQLException("Stok produk tidak mencukupi.");
                }
            }
        }

        connection.commit();

    } catch (SQLException e) {
        connection.rollback();
        throw e;
    } finally {
        connection.setAutoCommit(true);
        connection.close();
    }
}

public List<Transaction> getCustomerHistory(int idCustomer) throws SQLException {
    List<Transaction> history = new ArrayList<>();

    String sql = """
            SELECT * FROM transactions
            WHERE id_customer = ? AND status = 'Diterima'
            ORDER BY id_transaksi DESC
            """;

    try (Connection connection = DatabaseConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setInt(1, idCustomer);

        try (ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                history.add(new Transaction(
                    result.getInt("id_transaksi"),
                    result.getInt("id_customer"),
                    java.time.LocalDate.parse(result.getString("tanggal")),
                    result.getDouble("total_harga"),
                    result.getString("metode_pembayaran"),
                    result.getString("status")
                ));
            }
        }
    }

    return history;
}

}

