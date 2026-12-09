package repository;

import model.Customer;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CustomerRepository {

    public Customer login(String username, String password) {
        String sql = "SELECT * FROM customers WHERE username = ? AND password = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, username);
            statement.setString(2, password);

            ResultSet result = statement.executeQuery();

            if (result.next()) {
                return new Customer(
                    result.getInt("id_customer"),
                    result.getString("username"),
                    result.getString("password"),
                    result.getString("nama_customer")
                );
            }

        } catch (SQLException e) {
            System.out.println("Login customer gagal: " + e.getMessage());
        }

        return null;
    }

    public boolean register(String username, String password, String namaCustomer) {
        String sql = "INSERT INTO customers (username, password, nama_customer) VALUES (?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, username);
            statement.setString(2, password);
            statement.setString(3, namaCustomer);

            statement.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Pendaftaran gagal: " + e.getMessage());
            return false;
        }
    }
}