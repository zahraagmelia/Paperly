
import javax.swing.SwingUtilities;
import view.admin.AdminLogin;
import repository.DatabaseInitializer;
import repository.AdminRepository;

public class Main {

    public static void main(String[] args) {

        // Membuat tabel database
        DatabaseInitializer.createTables();

        // Membuat akun admin default
        AdminRepository adminRepository = new AdminRepository();
        adminRepository.createDefaultAdmin();

        // Membuka halaman login
        SwingUtilities.invokeLater(() -> {
            new AdminLogin().setVisible(true);
        });
    }
}
