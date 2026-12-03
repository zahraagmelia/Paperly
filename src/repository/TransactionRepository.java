package repository;

import model.Transaction;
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
}

