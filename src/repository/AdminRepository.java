
package repository;

import model.Admin;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdminRepository {

    public Admin login(String username, String password) {

        String sql = "SELECT * FROM admins WHERE username = ? AND password = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, username);
            statement.setString(2, password);

            ResultSet result = statement.executeQuery();

            if (result.next()) {
                return new Admin(
                    result.getInt("id_admin"),
                    result.getString("username"),
                    result.getString("password"),
                    result.getString("nama_admin")
                );
            }

        } catch (SQLException e) {
            System.out.println("Login gagal: " + e.getMessage());
        }

        return null;
    }


    public void createDefaultAdmin() {

        String sql = "INSERT OR IGNORE INTO admins (username, password, nama_admin) VALUES (?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, "admin");
            statement.setString(2, "paperly123");
            statement.setString(3, "Administrator");

            statement.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Gagal membuat akun admin: " + e.getMessage());
        }
    }

}
