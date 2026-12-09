package payment;

public class CODPayment implements PaymentMethod {

    @Override
    public String getNamaMetode() {
        return "COD";
    }

    @Override
    public String prosesPembayaran(double total) {
        return "Metode COD dipilih.\n"
                + "Total pembayaran: Rp " + String.format("%,.0f", total)
                + "\nSilakan bayar saat pesanan diterima.";
    }
}