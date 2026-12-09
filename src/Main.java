
import javax.swing.*;
import repository.DatabaseInitializer;
import repository.AdminRepository;
import view.admin.AdminLogin;
import view.customer.CustomerLogin;

public class Main {

    public static void main(String[] args) {

        DatabaseInitializer.createTables();

        AdminRepository adminRepository = new AdminRepository();
        adminRepository.createDefaultAdmin();

        SwingUtilities.invokeLater(() -> {

            String[] pilihan = {
                "Login Admin",
                "Login Customer"
            };

            int result = JOptionPane.showOptionDialog(
                null,
                "Selamat datang di Paperly!\nSilakan pilih jenis akun.",
                "Paperly - Your Everyday Stationery Store",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                pilihan,
                pilihan[0]
            );

            if (result == 0) {
                new AdminLogin().setVisible(true);
            } else if (result == 1) {
                new CustomerLogin().setVisible(true);
            }

        });
    }
}
