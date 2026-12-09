package repository;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseInitializer {

    public static void createTables() {

        String adminTable = """
                CREATE TABLE IF NOT EXISTS admins (
                    id_admin INTEGER PRIMARY KEY AUTOINCREMENT,
                    username TEXT NOT NULL UNIQUE,
                    password TEXT NOT NULL,
                    nama_admin TEXT NOT NULL
                )
                """;

String customerTable = """
        CREATE TABLE IF NOT EXISTS customers (
            id_customer INTEGER PRIMARY KEY AUTOINCREMENT,
            username TEXT NOT NULL UNIQUE,
            password TEXT NOT NULL,
            nama_customer TEXT NOT NULL
        )
        """;

        String productTable = """
                CREATE TABLE IF NOT EXISTS products (
                    id_produk INTEGER PRIMARY KEY AUTOINCREMENT,
                    nama_produk TEXT NOT NULL,
                    harga REAL NOT NULL,
                    stok INTEGER NOT NULL,
                    kategori TEXT NOT NULL
                )
                """;

        String transactionTable = """
                CREATE TABLE IF NOT EXISTS transactions (
                    id_transaksi INTEGER PRIMARY KEY AUTOINCREMENT,
                    id_customer INTEGER NOT NULL,
                    tanggal TEXT NOT NULL,
                    total_harga REAL NOT NULL,
                    metode_pembayaran TEXT NOT NULL,
                    status TEXT NOT NULL
                )
                """;

String transactionDetailTable = """
        CREATE TABLE IF NOT EXISTS transaction_details (
            id_detail INTEGER PRIMARY KEY AUTOINCREMENT,
            id_transaksi INTEGER NOT NULL,
            id_produk INTEGER NOT NULL,
            jumlah INTEGER NOT NULL,
            harga REAL NOT NULL
        )
        """;

        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement()) {

            statement.execute(adminTable);
statement.execute(customerTable);
            statement.execute(productTable);
            statement.execute(transactionTable);
statement.execute(transactionDetailTable);

            System.out.println("Database Paperly berhasil dibuat!");

        } catch (SQLException e) {
            System.out.println("Gagal membuat database: " + e.getMessage());
        }
    }
}
