package payment;

public class EWalletPayment implements PaymentMethod {

    @Override
    public String getNamaMetode() {
        return "E-Wallet";
    }

    @Override
    public String prosesPembayaran(double total) {
        return "Pembayaran E-Wallet dipilih.\n"
                + "Total pembayaran: Rp " + String.format("%,.0f", total)
                + "\nSilakan lanjutkan pembayaran melalui E-Wallet.";
    }
}